import React, { useState, useEffect } from 'react';

const App = () => {
  const [logs, setLogs] = useState([]);
  const [formData, setFormData] = useState({ subject: '', duration: '', description: '' });
  const [isLoading, setIsLoading] = useState(false);

  // 1. Fetch data from your Java Backend (Once converted to an API)
  const fetchLogs = async () => {
    try {
      // Note: This URL will point to your Java Spring Boot server
      const response = await fetch('http://localhost:8080/api/logs');
      if (response.ok) {
        const data = await response.json();
        setLogs(data);
      }
    } catch (error) {
      console.error("Error fetching logs:", error);
      // Fallback dummy data for visualization before your API is ready
      setLogs([
        { id: 1, date: '2026-07-07', subject: 'Machine Learning Architecture', duration: 2.5, description: 'Studied ensemble methods and random forests.' },
        { id: 2, date: '2026-07-06', subject: 'Web Security', duration: 1.5, description: 'Reviewed HTTP vs HTTPS protocol differences.' }
      ]);
    }
  };

  useEffect(() => {
    fetchLogs();
  }, []);

  // 2. Handle Form Input changes
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  // 3. Submit new log to Java Backend
  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsLoading(true);

    try {
      const response = await fetch('http://localhost:8080/api/logs', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData)
      });

      if (response.ok) {
        setFormData({ subject: '', duration: '', description: '' });
        fetchLogs(); // Refresh the list
      }
    } catch (error) {
      console.error("Error saving log:", error);
      // Simulating a successful save for UI demonstration
      const newLog = { 
        id: Date.now(), 
        date: new Date().toISOString().split('T')[0], 
        ...formData 
      };
      setLogs([newLog, ...logs]);
      setFormData({ subject: '', duration: '', description: '' });
    } finally {
      setIsLoading(false);
    }
  };

  // 4. Trigger CSV Export from Backend
  const handleExport = async () => {
    try {
      window.open('http://localhost:8080/api/logs/export', '_blank');
    } catch (error) {
      alert("Backend API not connected yet for export.");
    }
  };

  return (
    <div className="min-h-screen bg-stone-50 text-stone-800 font-sans p-8">
      <div className="max-w-5xl mx-auto">
        
        {/* Header section */}
        <header className="flex justify-between items-center mb-10 border-b border-stone-200 pb-6">
          <div>
            <h1 className="text-3xl font-bold text-stone-900 tracking-tight">Marvellous Tracker</h1>
            <p className="text-stone-500 mt-1">Focus. Record. Grow.</p>
          </div>
          <button 
            onClick={handleExport}
            className="bg-stone-200 hover:bg-stone-300 text-stone-700 px-4 py-2 rounded-md transition-colors font-medium shadow-sm"
          >
            Export to CSV
          </button>
        </header>

        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          
          {/* Form Section */}
          <div className="lg:col-span-1">
            <div className="bg-white p-6 rounded-xl shadow-sm border border-stone-100">
              <h2 className="text-xl font-semibold mb-4 text-stone-800">Log Session</h2>
              <form onSubmit={handleSubmit} className="space-y-4">
                
                <div>
                  <label className="block text-sm font-medium text-stone-600 mb-1">Subject</label>
                  <input 
                    type="text" 
                    name="subject"
                    value={formData.subject}
                    onChange={handleInputChange}
                    className="w-full border border-stone-300 rounded-md p-2 focus:ring-2 focus:ring-emerald-500 focus:border-emerald-500 outline-none transition-all"
                    placeholder="e.g., Data Structures"
                    required 
                  />
                </div>

                <div>
                  <label className="block text-sm font-medium text-stone-600 mb-1">Duration (Hours)</label>
                  <input 
                    type="number" 
                    step="0.1"
                    name="duration"
                    value={formData.duration}
                    onChange={handleInputChange}
                    className="w-full border border-stone-300 rounded-md p-2 focus:ring-2 focus:ring-emerald-500 focus:border-emerald-500 outline-none transition-all"
                    placeholder="e.g., 2.5"
                    required 
                  />
                </div>

                <div>
                  <label className="block text-sm font-medium text-stone-600 mb-1">Description</label>
                  <textarea 
                    name="description"
                    value={formData.description}
                    onChange={handleInputChange}
                    className="w-full border border-stone-300 rounded-md p-2 h-24 resize-none focus:ring-2 focus:ring-emerald-500 focus:border-emerald-500 outline-none transition-all"
                    placeholder="What did you focus on?"
                    required 
                  ></textarea>
                </div>

                <button 
                  type="submit" 
                  disabled={isLoading}
                  className="w-full bg-emerald-600 hover:bg-emerald-700 text-white font-medium py-2 px-4 rounded-md shadow-sm transition-colors mt-2"
                >
                  {isLoading ? 'Saving...' : 'Save Study Log'}
                </button>
              </form>
            </div>
          </div>

          {/* Data Visualization / List Section */}
          <div className="lg:col-span-2">
            <div className="bg-white rounded-xl shadow-sm border border-stone-100 overflow-hidden">
              <div className="bg-stone-100/50 px-6 py-4 border-b border-stone-100">
                <h2 className="text-xl font-semibold text-stone-800">Recent Activity</h2>
              </div>
              
              <div className="divide-y divide-stone-100">
                {logs.length === 0 ? (
                  <div className="p-8 text-center text-stone-500">
                    No study logs yet. Start tracking your progress!
                  </div>
                ) : (
                  logs.map((log) => (
                    <div key={log.id} className="p-6 hover:bg-stone-50 transition-colors">
                      <div className="flex justify-between items-start mb-2">
                        <div>
                          <h3 className="font-semibold text-lg text-emerald-800">{log.subject}</h3>
                          <p className="text-sm text-stone-500">{log.date}</p>
                        </div>
                        <span className="bg-emerald-100 text-emerald-800 text-xs font-semibold px-3 py-1 rounded-full">
                          {log.duration} hrs
                        </span>
                      </div>
                      <p className="text-stone-600 mt-2">{log.description}</p>
                    </div>
                  ))
                )}
              </div>
            </div>
          </div>

        </div>
      </div>
    </div>
  );
};

export default App;