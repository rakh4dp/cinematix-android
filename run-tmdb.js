const { spawn } = require('child_process');

// Jalankan server tmdb menggunakan npx secara diam-diam
const child = spawn('npx', ['-y', 'tmdb-mcp-server'], {
    env: { ...process.env, TMDB_ACCESS_TOKEN: process.env.TMDB_ACCESS_TOKEN },
    shell: true,
    stdio: ['inherit', 'pipe', 'inherit'] // Tangkap output stdout agar bisa disaring
});

child.stdout.on('data', (data) => {
    const str = data.toString();
    // Hanya teruskan data jika itu adalah format JSON/MCP yang valid, abaikan banner teks dekoratif
    if (str.trim().startsWith('{') || str.includes('"jsonrpc"')) {
        process.stdout.write(data);
    }
});