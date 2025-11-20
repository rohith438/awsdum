import http from 'http';


const server = http.createServer((req, res) => {
  // Check the URL path
  if (req.url === '/user') {
    const user = {
      name: 'John Doe',
      age: 25,
      city: 'Hyderabad'
    };

    // Set header for JSON response
    res.writeHead(200, { 'Content-Type': 'application/json' });

    // Send JSON data
    res.end(JSON.stringify(user));
  } else {
    // Handle other routes
    res.writeHead(404, { 'Content-Type': 'text/plain' });
    res.end('404 Not Found');
  }
});

// Listen on port 4003
server.listen(4003, () => {
  console.log('✅ Server running at http://localhost:4003');
});
