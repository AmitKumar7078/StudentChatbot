document.addEventListener('DOMContentLoaded', () => {
  const toast = document.querySelector('[data-toast]');
  if (toast) {
    setTimeout(() => toast.classList.add('d-none'), 3000);
  }
});
