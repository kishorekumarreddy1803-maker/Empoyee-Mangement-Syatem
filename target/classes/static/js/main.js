// Common JS functions for EMS

function checkAuth() {
    const token = localStorage.getItem('token');
    if (!token) {
        window.location.href = 'index.html';
        return;
    }
    
    const email = localStorage.getItem('email');
    const userEmailEl = document.getElementById('userEmail');
    if (userEmailEl && email) {
        userEmailEl.textContent = email;
    }
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    localStorage.removeItem('email');
    window.location.href = 'index.html';
}

async function fetchWithAuth(url, options = {}) {
    const token = localStorage.getItem('token');
    
    // Check if token is appended in query params (for file downloads like PDF/Excel)
    if (url.includes('?token=')) {
        // Just let it pass
    } else {
        if (!options.headers) {
            options.headers = {};
        }
        options.headers['Authorization'] = `Bearer ${token}`;
    }

    const response = await fetch(url, options);
    
    if (response.status === 401 || response.status === 403) {
        logout();
    }
    
    return response;
}
