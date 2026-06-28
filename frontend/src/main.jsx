import React, { useEffect, useMemo, useState } from 'react';
import { createRoot } from 'react-dom/client';
import './styles.css';

const emptyDashboard = {
  users: [],
  todayLectures: [],
  lectures: [],
  positions: [],
  covidCases: []
};

function App() {
  const [credentials, setCredentials] = useState(() => JSON.parse(localStorage.getItem('huaAuth') || 'null'));
  const [currentUser, setCurrentUser] = useState(null);
  const [data, setData] = useState(emptyDashboard);
  const [message, setMessage] = useState('');

  const authHeader = useMemo(() => {
    if (!credentials) {
      return {};
    }
    return { Authorization: `Basic ${btoa(`${credentials.username}:${credentials.password}`)}` };
  }, [credentials]);

  const loadDashboard = () => fetch('/api/dashboard', { headers: authHeader })
    .then((response) => {
      if (!response.ok) {
        throw new Error('Unauthorized');
      }
      return response.json();
    })
    .then(setData);

  useEffect(() => {
    if (!credentials) {
      return;
    }
    fetch('/api/me', { headers: authHeader })
      .then((response) => {
        if (!response.ok) {
          throw new Error('Unauthorized');
        }
        return response.json();
      })
      .then((user) => {
        setCurrentUser(user);
        return loadDashboard();
      })
      .catch(() => {
        localStorage.removeItem('huaAuth');
        setCredentials(null);
        setCurrentUser(null);
        setMessage('Login failed. Try admin/admin or it2024001/student.');
      });
  }, [credentials, authHeader]);

  const login = (values) => {
    const nextCredentials = { username: values.username, password: values.password };
    localStorage.setItem('huaAuth', JSON.stringify(nextCredentials));
    setMessage('');
    setCredentials(nextCredentials);
  };

  const logout = () => {
    localStorage.removeItem('huaAuth');
    setCredentials(null);
    setCurrentUser(null);
    setData(emptyDashboard);
    setMessage('Logged out.');
  };

  const post = (url, payload) => fetch(url, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', ...authHeader },
    body: JSON.stringify(payload)
  }).then((response) => {
    if (!response.ok) {
      throw new Error('Request failed');
    }
    setMessage('Saved successfully.');
    return loadDashboard();
  }).catch(() => setMessage('Could not save. Please check the form values and login status.'));

  const submit = (handler) => (event) => {
    event.preventDefault();
    const values = Object.fromEntries(new FormData(event.currentTarget));
    handler(values);
    event.currentTarget.reset();
  };

  if (!credentials || !currentUser) {
    return <LoginScreen message={message} onLogin={submit(login)} />;
  }

  return (
    <>
      <header className="hero">
        <p className="eyebrow">Spring Boot API + React client</p>
        <h1>HUA Covid-19 Tracker</h1>
        <p>
          Signed in as <strong>{currentUser.displayName}</strong> ({currentUser.role}).
          Use admin/admin or it2024001/student in the seeded demo.
        </p>
        <button className="secondary-button" onClick={logout}>Log out</button>
      </header>

      <main>
        <section className="grid stats-grid" aria-label="Dashboard statistics">
          <Stat label="Users" value={data.users.length} />
          <Stat label="Today's lectures" value={data.todayLectures.length} />
          <Stat label="Seat positions" value={data.positions.length} />
          <Stat label="COVID cases" value={data.covidCases.length} />
        </section>

        {message && <p className="message">{message}</p>}

        <section className="grid forms-grid" aria-label="Actions">
          <ActionCard title="Add user">
            <form onSubmit={submit((values) => post('/api/users', values))}>
              <Field label="Username" name="username" />
              <Field label="Display name" name="displayName" />
              <Field label="Password" name="password" type="password" />
              <label htmlFor="role">Role</label>
              <select id="role" name="role">
                <option>USER</option>
                <option>ADMIN</option>
              </select>
              <button>Create user</button>
            </form>
          </ActionCard>

          <ActionCard title="Add lecture">
            <form onSubmit={submit((values) => post('/api/lectures', values))}>
              <Field label="Lesson" name="lesson" />
              <Field label="Professor" name="professor" />
              <Field label="Type" name="lessonType" defaultValue="Required" />
              <Field label="Date" name="date" type="date" />
              <Field label="Starts" name="startingHour" type="time" />
              <Field label="Ends" name="endingHour" type="time" />
              <Field label="Room" name="amphitheater" />
              <button>Add lecture</button>
            </form>
          </ActionCard>

          <ActionCard title="Declare COVID case">
            <form onSubmit={submit((values) => post('/api/covid-cases', values))}>
              <Field label="Username" name="username" defaultValue={currentUser.username} />
              <Field label="Diagnosis date" name="diagnosisDate" type="date" />
              <button>Submit case</button>
            </form>
          </ActionCard>

          <ActionCard title="Reserve seat">
            <form onSubmit={submit((values) => post(`/api/lectures/${values.lectureId}/positions`, values))}>
              <label htmlFor="lectureId">Lecture</label>
              <select id="lectureId" name="lectureId">
                {data.lectures.map((lecture) => (
                  <option key={lecture.id} value={lecture.id}>{lecture.lesson} #{lecture.id}</option>
                ))}
              </select>
              <Field label="Username" name="username" defaultValue={currentUser.username} />
              <Field label="Seat number" name="positionNumber" />
              <button>Reserve seat</button>
            </form>
          </ActionCard>
        </section>

        <section className="grid tables-grid" aria-label="Current data">
          <DataTable title="Lectures" rows={data.lectures} columns={[
            ['id', 'ID'],
            ['lesson', 'Lesson'],
            ['professor', 'Professor'],
            ['date', 'Date'],
            ['amphitheater', 'Room']
          ]} />
          <DataTable title="Positions" rows={data.positions} columns={[
            ['id', 'ID'],
            ['username', 'Username'],
            ['lectureId', 'Lecture'],
            ['positionNumber', 'Seat']
          ]} />
          <DataTable title="COVID cases" rows={data.covidCases} columns={[
            ['id', 'ID'],
            ['username', 'Username'],
            ['diagnosisDate', 'Diagnosis date']
          ]} />
        </section>
      </main>
    </>
  );
}

function LoginScreen({ message, onLogin }) {
  return (
    <main className="login-page">
      <section className="card login-card">
        <span className="pill">Authentication required</span>
        <h1>HUA Covid-19 Tracker</h1>
        <p>Sign in with the seeded demo accounts: admin/admin or it2024001/student.</p>
        <form onSubmit={onLogin}>
          <Field label="Username" name="username" defaultValue="admin" />
          <Field label="Password" name="password" type="password" defaultValue="admin" />
          <button>Sign in</button>
        </form>
        {message && <p className="message">{message}</p>}
      </section>
    </main>
  );
}

function Stat({ label, value }) {
  return (
    <article className="card stat-card">
      <span className="pill">Live demo</span>
      <strong>{value}</strong>
      <span>{label}</span>
    </article>
  );
}

function ActionCard({ title, children }) {
  return (
    <article className="card">
      <h2>{title}</h2>
      {children}
    </article>
  );
}

function Field({ label, name, type = 'text', defaultValue = '' }) {
  return (
    <>
      <label htmlFor={name}>{label}</label>
      <input id={name} name={name} type={type} defaultValue={defaultValue} required />
    </>
  );
}

function DataTable({ title, rows, columns }) {
  return (
    <article className="card table-card">
      <h2>{title}</h2>
      <table>
        <thead>
          <tr>{columns.map(([, label]) => <th key={label}>{label}</th>)}</tr>
        </thead>
        <tbody>
          {rows.map((row) => (
            <tr key={row.id || row.username}>
              {columns.map(([key]) => <td key={key}>{row[key]}</td>)}
            </tr>
          ))}
        </tbody>
      </table>
    </article>
  );
}

createRoot(document.getElementById('root')).render(<App />);
