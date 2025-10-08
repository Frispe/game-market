// Order Pages JavaScript

document.addEventListener('DOMContentLoaded', function() {
    initializeOrderPage();
});

function initializeOrderPage() {
    // Инициализация страницы заказа
    initializeFormValidation();
    initializePaymentMethods();
    initializeModal();
}

// Валидация формы
function initializeFormValidation() {
    const form = document.querySelector('.checkout-form');
    if (!form) return;
    
    const emailInput = document.querySelector('#email');
    const paymentRadios = document.querySelectorAll('input[name="paymentMethod"]');
    const submitBtn = document.querySelector('button[type="submit"]');
    
    // Валидация email
    if (emailInput) {
        emailInput.addEventListener('blur', validateEmail);
        emailInput.addEventListener('input', clearEmailError);
    }
    
    // Валидация способа оплаты
    paymentRadios.forEach(radio => {
        radio.addEventListener('change', validatePaymentMethod);
    });
    
    // Валидация при отправке формы
    if (form) {
        form.addEventListener('submit', function(e) {
            if (!validateForm()) {
                e.preventDefault();
                showNotification('Пожалуйста, заполните все обязательные поля', 'error');
            }
        });
    }
}

function validateEmail() {
    const emailInput = document.querySelector('#email');
    const email = emailInput.value.trim();
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    
    if (!email) {
        showFieldError(emailInput, 'Email обязателен');
        return false;
    } else if (!emailRegex.test(email)) {
        showFieldError(emailInput, 'Некорректный формат email');
        return false;
    } else {
        clearFieldError(emailInput);
        return true;
    }
}

function validatePaymentMethod() {
    const paymentRadios = document.querySelectorAll('input[name="paymentMethod"]');
    const isSelected = Array.from(paymentRadios).some(radio => radio.checked);
    
    if (!isSelected) {
        showNotification('Выберите способ оплаты', 'error');
        return false;
    }
    
    return true;
}

function validateForm() {
    const emailValid = validateEmail();
    const paymentValid = validatePaymentMethod();
    
    return emailValid && paymentValid;
}

function showFieldError(input, message) {
    clearFieldError(input);
    
    const errorDiv = document.createElement('div');
    errorDiv.className = 'field-error';
    errorDiv.textContent = message;
    errorDiv.style.cssText = `
        color: #ef4444;
        font-size: 0.85rem;
        margin-top: 5px;
        animation: slideIn 0.3s ease-out;
    `;
    
    input.parentNode.appendChild(errorDiv);
    input.style.borderColor = '#ef4444';
}

function clearFieldError(input) {
    const existingError = input.parentNode.querySelector('.field-error');
    if (existingError) {
        existingError.remove();
    }
    input.style.borderColor = '';
}

function clearEmailError() {
    const emailInput = document.querySelector('#email');
    clearFieldError(emailInput);
}

// Инициализация способов оплаты
function initializePaymentMethods() {
    const paymentLabels = document.querySelectorAll('.payment-label');
    
    paymentLabels.forEach(label => {
        label.addEventListener('click', function() {
            // Убираем активный класс с других элементов
            paymentLabels.forEach(l => l.classList.remove('active'));
            // Добавляем активный класс к текущему элементу
            this.classList.add('active');
        });
    });
}

// Инициализация модального окна
function initializeModal() {
    const modal = document.getElementById('contactModal');
    if (!modal) return;
    
    // Закрытие модального окна при клике вне его
    modal.addEventListener('click', function(e) {
        if (e.target === modal) {
            closeContactModal();
        }
    });
    
    // Закрытие модального окна при нажатии Escape
    document.addEventListener('keydown', function(e) {
        if (e.key === 'Escape' && modal.style.display === 'block') {
            closeContactModal();
        }
    });
}

// Показать модальное окно
function showContactModal() {
    const modal = document.getElementById('contactModal');
    if (modal) {
        modal.style.display = 'block';
        document.body.style.overflow = 'hidden'; // Блокируем прокрутку
    }
}

// Закрыть модальное окно
function closeContactModal() {
    const modal = document.getElementById('contactModal');
    if (modal) {
        modal.style.display = 'none';
        document.body.style.overflow = ''; // Восстанавливаем прокрутку
    }
}

// Функция показа уведомлений
function showNotification(message, type = 'info') {
    // Удаляем существующие уведомления
    const existingNotifications = document.querySelectorAll('.notification');
    existingNotifications.forEach(notification => notification.remove());
    
    // Создаем элемент уведомления
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.innerHTML = `
        <div class="notification-content">
            <span class="notification-message">${message}</span>
            <button class="notification-close">&times;</button>
        </div>
    `;
    
    // Добавляем стили
    const colors = {
        success: '#10b981',
        error: '#ef4444',
        info: '#3b82f6',
        warning: '#f59e0b'
    };
    
    notification.style.cssText = `
        position: fixed;
        top: 100px;
        right: 20px;
        background: ${colors[type] || colors.info};
        color: white;
        padding: 1rem 1.5rem;
        border-radius: 10px;
        box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        z-index: 1001;
        transform: translateX(100%);
        transition: transform 0.3s ease;
        max-width: 300px;
        font-family: 'Comfortaa', cursive;
    `;
    
    // Добавляем на страницу
    document.body.appendChild(notification);
    
    // Анимация появления
    setTimeout(() => {
        notification.style.transform = 'translateX(0)';
    }, 100);
    
    // Кнопка закрытия
    const closeBtn = notification.querySelector('.notification-close');
    closeBtn.addEventListener('click', () => {
        removeNotification(notification);
    });
    
    // Автоматическое удаление через 5 секунд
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

// Анимации для полей формы
function addFormAnimations() {
    const inputs = document.querySelectorAll('.form-input, .form-textarea');
    
    inputs.forEach(input => {
        input.addEventListener('focus', function() {
            this.parentNode.classList.add('focused');
        });
        
        input.addEventListener('blur', function() {
            if (!this.value) {
                this.parentNode.classList.remove('focused');
            }
        });
    });
}

// Инициализация анимаций при загрузке
document.addEventListener('DOMContentLoaded', function() {
    addFormAnimations();
});

// Добавляем CSS анимации
const style = document.createElement('style');
style.textContent = `
    @keyframes slideIn {
        from {
            opacity: 0;
            transform: translateY(-10px);
        }
        to {
            opacity: 1;
            transform: translateY(0);
        }
    }
    
    .form-group.focused .form-label {
        color: #8b5cf6;
        transform: translateY(-2px);
    }
    
    .payment-label.active {
        border-color: #8b5cf6 !important;
        background: rgba(139, 92, 246, 0.15) !important;
        box-shadow: 0 0 20px rgba(139, 92, 246, 0.4) !important;
    }
    
    .notification-close {
        background: none;
        border: none;
        color: white;
        font-size: 1.2rem;
        cursor: pointer;
        margin-left: 10px;
        opacity: 0.8;
        transition: opacity 0.3s ease;
    }
    
    .notification-close:hover {
        opacity: 1;
    }
`;
document.head.appendChild(style);

