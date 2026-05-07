document.getElementById('lottoForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    // UI Elements
    const submitBtn = document.getElementById('submitBtn');
    const btnText = submitBtn.querySelector('span');
    const loader = document.getElementById('loader');
    const resultContainer = document.getElementById('resultContainer');
    const ticketsList = document.getElementById('ticketsList');
    const statsGrid = document.getElementById('statsGrid');
    
    // Collect Data
    const buyAmount = parseInt(document.getElementById('buyAmount').value);
    const bonusNumber = parseInt(document.getElementById('bonusNumber').value);
    
    const winInputs = document.querySelectorAll('.win-num');
    const winningNumbers = Array.from(winInputs).map(input => parseInt(input.value));
    
    // Simple Validation
    if(new Set(winningNumbers).size !== 6) {
        alert("당첨 번호 6개는 중복될 수 없습니다.");
        return;
    }
    
    // Loading State
    btnText.classList.add('hidden');
    loader.classList.remove('hidden');
    submitBtn.disabled = true;
    
    try {
        const response = await fetch('/api/lotto/play', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                buyAmount,
                winningNumbers,
                bonusNumber
            })
        });
        
        if (!response.ok) {
            const errText = await response.text();
            throw new Error(errText || "서버 통신 에러가 발생했습니다.");
        }
        
        const data = await response.json();
        
        // Render Results
        renderTickets(data.buyResult, ticketsList, winningNumbers, bonusNumber);
        renderStats(data.statistics, statsGrid);
        
        // Show Result Container
        resultContainer.classList.remove('hidden');
        
        // Scroll to results
        resultContainer.scrollIntoView({ behavior: 'smooth' });
        
    } catch (error) {
        alert(error.message);
    } finally {
        // Reset Button
        btnText.classList.remove('hidden');
        loader.classList.add('hidden');
        submitBtn.disabled = false;
    }
});

function renderTickets(buyResult, container, winningNumbers, bonusNumber) {
    document.getElementById('ticketsSummary').textContent = 
        `총 ${buyResult.count}장 구매 (잔돈 ${buyResult.changes}원)`;
        
    container.innerHTML = '';
    
    buyResult.tickets.forEach((ticket, idx) => {
        const row = document.createElement('div');
        row.className = 'ticket-row';
        row.style.animationDelay = `${idx * 0.05}s`;
        
        ticket.numbers.forEach(numObj => {
            const num = numObj.number;
            const ball = document.createElement('div');
            ball.className = 'lotto-ball';
            
            // Check for match
            if (winningNumbers.includes(num)) {
                ball.classList.add('matched');
            } else if (num === bonusNumber) {
                ball.classList.add('matched-bonus');
            } else {
                ball.classList.add('unmatched');
            }
            
            ball.textContent = num;
            ball.style.backgroundColor = getBallColor(num);
            row.appendChild(ball);
        });
        
        container.appendChild(row);
    });
}

function renderStats(statistics, container) {
    container.innerHTML = '';
    
    // rank names mapper based on domain ENUM
    const rankLabels = {
        'FIRST': '1등 (6개 일치)',
        'SECOND': '2등 (5개 + 보너스)',
        'THIRD': '3등 (5개 일치)',
        'FOURTH': '4등 (4개 일치)',
        'FIFTH': '5등 (3개 일치)'
    };
    
    const results = statistics.winResult.allResults;
    const order = ['FIFTH', 'FOURTH', 'THIRD', 'SECOND', 'FIRST'];
    
    order.forEach(rank => {
        const count = results[rank] || 0;
        
        const card = document.createElement('div');
        card.className = 'stat-card';
        card.innerHTML = `
            <div class="stat-rank">${rankLabels[rank]}</div>
            <div class="stat-count">${count}명</div>
        `;
        container.appendChild(card);
    });
    
    // Set Yield
    document.getElementById('yieldValue').textContent = statistics.yield.toFixed(2);
}

function getBallColor(num) {
    if (num <= 10) return 'var(--ball-1)';
    if (num <= 20) return 'var(--ball-2)';
    if (num <= 30) return 'var(--ball-3)';
    if (num <= 40) return 'var(--ball-4)';
    return 'var(--ball-5)';
}
