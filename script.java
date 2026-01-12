document.addEventListener('DOMContentLoaded', () => {
    
    const searchInput = document.getElementById('siteSearch');
    const cards = document.querySelectorAll('.service-card, .enh-item, .prod-card, .machine-card');

    searchInput.addEventListener('input', (event) => {
        const searchText = event.target.value.toLowerCase();

        cards.forEach(card => {
            const content = card.innerText.toLowerCase();
            if (content.includes(searchText)) {
                card.style.display = "flex";
                if(card.classList.contains('service-card')) {
                    card.style.display = "block";
                }
                card.style.opacity = "1";
            } else {
                card.style.opacity = "0";
                setTimeout(() => {
                    if(card.style.opacity === "0") {
                        card.style.display = "none";
                    }
                }, 300);
            }
        });
    });

    const links = document.querySelectorAll('a[href^="#"]');
    links.forEach(link => {
        link.addEventListener('click', function (e) {
            e.preventDefault();
            const targetId = this.getAttribute('href');
            const targetElement = document.querySelector(targetId);
            
            if (targetElement) {
                window.scrollTo({
                    top: targetElement.offsetTop - 100,
                    behavior: 'smooth'
                });
            }
        });
    });

    const observerOptions = {
        threshold: 0.1
    };

    const revealOnScroll = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('visible');
            }
        });
    }, observerOptions);

    const itemsToWatch = document.querySelectorAll('.glass-card, .machine-card, .enhancement-box, .prod-card');
    
    itemsToWatch.forEach(item => {
        item.style.opacity = "0";
        item.style.transform = "translateY(20px)";
        item.style.transition = "all 0.5s ease-in-out";
        revealOnScroll.observe(item);
    });

    const animationStyles = document.createElement('style');
    animationStyles.innerHTML = `
        .visible {
            opacity: 1 !important;
            transform: translateY(0) !important;
        }
    `;
    document.head.appendChild(animationStyles);

});