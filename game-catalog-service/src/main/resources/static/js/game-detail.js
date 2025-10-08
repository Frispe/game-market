// Game Detail Page JavaScript

document.addEventListener('DOMContentLoaded', function() {
    // Initialize game detail functionality
    initializeGameDetail();
});

function initializeGameDetail() {
    // Инициализация кнопки покупки
    const buyButton = document.querySelector('.buy-btn');
    if (buyButton) {
        buyButton.addEventListener('click', function(e) {
            e.preventDefault();
            const gameId = this.getAttribute('data-game-id');
            console.log('Buy button clicked, gameId:', gameId);
            buyGame(gameId);
        });
    }
}


// Функция покупки игры
function buyGame(gameId) {
    console.log('buyGame called with gameId:', gameId);
    // Переходим на страницу оформления заказа
    window.location.href = `/order/checkout/${gameId}`;
}

// Делаем функцию доступной глобально
window.buyGame = buyGame;


function showNotification(message, type = 'info') {
    // Create notification element
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.innerHTML = `
        <div class="notification-content">
            <span class="notification-message">${message}</span>
            <button class="notification-close">&times;</button>
        </div>
    `;
    
    // Add styles
    notification.style.cssText = `
        position: fixed;
        top: 100px;
        right: 20px;
        background: ${type === 'success' ? '#27ae60' : type === 'error' ? '#e74c3c' : '#3498db'};
        color: white;
        padding: 1rem 1.5rem;
        border-radius: 10px;
        box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        z-index: 1000;
        transform: translateX(100%);
        transition: transform 0.3s ease;
        max-width: 300px;
    `;
    
    // Add to page
    document.body.appendChild(notification);
    
    // Animate in
    setTimeout(() => {
        notification.style.transform = 'translateX(0)';
    }, 100);
    
    // Close button functionality
    const closeBtn = notification.querySelector('.notification-close');
    closeBtn.addEventListener('click', () => {
        removeNotification(notification);
    });
    
    // Auto remove after 5 seconds
    setTimeout(() => {
        removeNotification(notification);
    }, 5000);
}

function removeNotification(notification) {
    notification.style.transform = 'translateX(100%)';
    setTimeout(() => {
        if (notification.parentNode) {
            notification.parentNode.removeChild(notification);
        }
    }, 300);
}

// Add pulse animation for notifications
const style = document.createElement('style');
style.textContent = `
    @keyframes pulse {
        0% { transform: scale(1); }
        50% { transform: scale(1.2); }
        100% { transform: scale(1); }
    }
    
    .notification-content {
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 1rem;
    }
    
    .notification-close {
        background: none;
        border: none;
        color: white;
        font-size: 1.5rem;
        cursor: pointer;
        padding: 0;
        width: 24px;
        height: 24px;
        display: flex;
        align-items: center;
        justify-content: center;
        border-radius: 50%;
        transition: background-color 0.2s ease;
    }
    
    .notification-close:hover {
        background-color: rgba(255, 255, 255, 0.2);
    }
`;
document.head.appendChild(style);

// Image lazy loading and error handling
document.addEventListener('DOMContentLoaded', function() {
    const gameImage = document.querySelector('.game-image');
    if (gameImage) {
        gameImage.addEventListener('error', function() {
            this.src = '/images/placeholder-game.jpg';
            this.alt = 'Изображение игры недоступно';
        });
        
        // Add loading effect
        gameImage.addEventListener('load', function() {
            this.style.opacity = '1';
        });
        
        // Set initial opacity for smooth loading only if image is not already loaded
        if (!gameImage.complete || gameImage.naturalHeight === 0) {
            gameImage.style.opacity = '0';
            gameImage.style.transition = 'opacity 0.3s ease';
        } else {
            // Image is already loaded, make it visible immediately
            gameImage.style.opacity = '1';
        }
    }
});

// Smooth scroll for anchor links
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        e.preventDefault();
        const target = document.querySelector(this.getAttribute('href'));
        if (target) {
            target.scrollIntoView({
                behavior: 'smooth',
                block: 'start'
            });
        }
    });
});

// Add to favorites functionality (for future implementation)
function addToFavorites(gameId) {
    let favorites = JSON.parse(localStorage.getItem('favorites') || '[]');
    
    if (favorites.includes(gameId)) {
        favorites = favorites.filter(id => id !== gameId);
        showNotification('Игра удалена из избранного', 'info');
    } else {
        favorites.push(gameId);
        showNotification('Игра добавлена в избранное', 'success');
    }
    
    localStorage.setItem('favorites', JSON.stringify(favorites));
}

// Share functionality
function shareGame() {
    if (navigator.share) {
        navigator.share({
            title: document.querySelector('.game-title').textContent,
            text: document.querySelector('.game-description p').textContent,
            url: window.location.href
        });
    } else {
        // Fallback: copy to clipboard
        navigator.clipboard.writeText(window.location.href).then(() => {
            showNotification('Ссылка скопирована в буфер обмена', 'success');
        });
    }
}
