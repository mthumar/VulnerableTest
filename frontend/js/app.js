$(document).ready(function() {
    
    // Check if user is logged in
    const userStr = localStorage.getItem('user'); // Intentional vulnerability: Storing sensitive data in localStorage
    
    if (window.location.pathname.endsWith('dashboard.html')) {
        if (!userStr) {
            window.location.href = 'login.html';
            return;
        }
        
        const user = JSON.parse(userStr);
        $('#userGreeting').text('Welcome, ' + user.username);
        
        loadTrades();
    }

    // Login Form Submission
    $('#loginForm').submit(function(e) {
        e.preventDefault();
        
        const username = $('#username').val();
        const password = $('#password').val();
        
        $.ajax({
            url: 'http://localhost:8080/api/login',
            type: 'POST',
            data: { username: username, password: password },
            success: function(user) {
                // Vulnerability: storing user object in local storage
                localStorage.setItem('user', JSON.stringify(user));
                window.location.href = 'dashboard.html';
            },
            error: function(xhr) {
                // Vulnerability: displaying raw error message from server
                $('#error-message').text(xhr.responseText || 'Login failed');
            }
        });
    });

    // Logout
    $('#logoutBtn').click(function() {
        $.post('http://localhost:8080/api/logout', function() {
            localStorage.removeItem('user');
            window.location.href = 'index.html';
        });
    });

    // Search Trades
    $('#searchBtn').click(function() {
        const query = $('#searchInput').val();
        
        $.get('http://localhost:8080/api/trades/search?q=' + encodeURIComponent(query), function(trades) {
            renderTrades(trades);
        });
    });

    function loadTrades() {
        $.get('http://localhost:8080/api/trades', function(trades) {
            renderTrades(trades);
        });
    }

    function renderTrades(trades) {
        const tbody = $('#tradesBody');
        // Intentional vulnerability: XSS via $.html() without sanitization
        let html = '';
        
        if (trades.length === 0) {
            html = '<tr><td colspan="4">No trades found.</td></tr>';
        } else {
            trades.forEach(function(trade) {
                // Vulnerable string concatenation - open to XSS
                html += '<tr>' +
                            '<td>' + trade.symbol + '</td>' +
                            '<td>' + trade.type + '</td>' +
                            '<td>' + trade.quantity + '</td>' +
                            '<td>$' + trade.price + '</td>' +
                        '</tr>';
            });
        }
        
        tbody.html(html);
    }
});
