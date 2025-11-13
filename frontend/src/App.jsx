import { useEffect, useState } from 'react'
import './App.css'

function App() {
  const [courselist, setcourselist] = useState([]);
  const [studentlist, setstudentlist] = useState([]);

  useEffect(() => {
    const fetchCourses = async () => {
      const r = await fetch("http://localhost:8080/api/courses");
      const data = await r.json();
      setcourselist(data);
    };
    fetchCourses();
  }, []);

  useEffect(() => {
    const fetchStudents = async () => {
      const r = await fetch("http://localhost:8080/api/students");
      const data = await r.json();
      setstudentlist(data);
    };
    fetchStudents();
  }, []);

  return (
    <div className="App">
      <div className="section">
        <h2>🎓 Course List</h2>
        {courselist.map((item, index) => (
          <div className="item" key={index}>
            <div className="index">#{index + 1}</div>
            <div><strong>Course:</strong> {item.courseName}</div>
            <div><strong>Duration:</strong> {item.duration}</div>
          </div>
        ))}
      </div>

      <div className="section">
        <h2>👩‍🎓 Student List</h2>
        {studentlist.map((item, index) => (
          <div className="item" key={index}>
            <div className="index">#{index + 1}</div>
            <div><strong>Name:</strong> {item.name}</div>
            <div><strong>Course ID:</strong> {item.course.courseId}</div>
            <div><strong>Balance:</strong> ₹{item.balance}</div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default App;
