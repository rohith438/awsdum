const express = require('express');
const morgan = require('morgan');
const path = require('path');

const app = express();
const PORT = 4000;

// Middleware
app.use((req, res, next) => {
  console.log(`${new Date().toISOString()} -> ${req.method} ${req.originalUrl}`);
  next();
});
app.use(express.json());
app.use(morgan('dev'));

app.use(express.static(path.join(__dirname, 'public')));

app.set('view engine', 'ejs');
app.set('views', path.join(__dirname, 'views'));

let students = [
  { id: 1, name: 'Alice' },
  { id: 2, name: 'Bob' },
  { id: 3, name: 'Charlie' }
];
let nextStudentId = 4;

app.get('/', (req, res) => { res.send('Welcome to Express!'); });

app.get('/about', (req, res) => {
  res.json({ name: 'Lemon', course: 'B.Tech AIML' });
});

app.get('/students', (req, res) => {
  console.log('Route used:', req.method);
  res.json({ students });
});

app.post('/students', (req, res) => {
  console.log('Route used:', req.method);
  const { name } = req.body;
  if (!name) return res.status(400).json({ error: 'Name is required' });
  const newStudent = { id: nextStudentId++, name };
  students.push(newStudent);
  res.status(201).json({ message: 'Student added', student: newStudent });
});

app.put('/students/:id', (req, res) => {
  console.log('Route used:', req.method);
  const id = parseInt(req.params.id, 10);
  const { name } = req.body;
  const student = students.find(s => s.id === id);
  if (!student) return res.status(404).json({ error: 'Student not found' });
  if (!name) return res.status(400).json({ error: 'Name is required' });
  student.name = name;
  res.json({ message: 'Student updated', student });
});

app.delete('/students/:id', (req, res) => {
  console.log('Route used:', req.method);
  const id = parseInt(req.params.id, 10);
  const idx = students.findIndex(s => s.id === id);
  if (idx === -1) return res.status(404).json({ error: 'Student not found' });
  const removed = students.splice(idx, 1)[0];
  res.json({ message: 'Student deleted', student: removed });
});

app.get('/users/:id', (req, res) => {
  const { id } = req.params;
  res.send(`User with ID = ${id}`);
});

app.get('/search', (req, res) => {
  res.json({ query: req.query });
});

app.get('/home', (req, res) => {
  res.render('message', { message: 'Hello from the server! This was rendered with EJS.' });
});

app.use((req, res) => { res.status(404).send('Not Found'); });

app.listen(PORT, () => {
  console.log(`Server listening on http://localhost:${PORT}`);
});
