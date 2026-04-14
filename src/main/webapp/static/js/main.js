// NEO-HUB — Main JavaScript

// Mobile nav toggle
document.addEventListener('DOMContentLoaded', function () {
  const toggle  = document.getElementById('navToggle');
  const navLinks = document.querySelector('.nav-links');
  if (toggle && navLinks) {
    toggle.addEventListener('click', () => {
      navLinks.classList.toggle('open');
    });
  }

  // Auto-dismiss alerts after 4 seconds
  const alerts = document.querySelectorAll('.alert');
  alerts.forEach(alert => {
    setTimeout(() => {
      alert.style.transition = 'opacity 0.5s';
      alert.style.opacity    = '0';
      setTimeout(() => alert.remove(), 500);
    }, 4000);
  });

  // Active nav link highlighting
  const currentPath = window.location.pathname;
  document.querySelectorAll('.nav-links a').forEach(link => {
    if (currentPath.includes(link.getAttribute('href'))) {
      link.style.background = 'var(--primary-light)';
      link.style.color      = 'var(--primary)';
    }
  });
});