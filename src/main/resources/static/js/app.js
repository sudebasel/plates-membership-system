const API_BASE = '';

const elements = {
    packagesGrid: document.getElementById('packagesGrid'),
    trainersGrid: document.getElementById('trainersGrid'),
    servicesGrid: document.getElementById('servicesGrid'),
    trainerSearch: document.getElementById('trainerSearch'),
    genderFilter: document.getElementById('genderFilter'),
    specializationFilter: document.getElementById('specializationFilter'),
    applyFilters: document.getElementById('applyFilters'),
    loginBtn: document.getElementById('loginBtn'),
    registerBtn: document.getElementById('registerBtn'),
    loginModal: document.getElementById('loginModal'),
    registerModal: document.getElementById('registerModal'),
    closeLogin: document.getElementById('closeLogin'),
    closeRegister: document.getElementById('closeRegister'),
    loginForm: document.getElementById('loginForm'),
    registerForm: document.getElementById('registerForm'),
    mobileMenuBtn: document.getElementById('mobileMenuBtn'),
    mobileMenu: document.getElementById('mobileMenu'),
    purchaseModal: document.getElementById('purchaseModal'),
    closePurchase: document.getElementById('closePurchase'),
    purchasePackageName: document.getElementById('purchasePackageName'),
    purchasePackagePrice: document.getElementById('purchasePackagePrice'),
    trainerSelectGroup: document.getElementById('trainerSelectGroup'),
    purchaseTrainer: document.getElementById('purchaseTrainer'),
    paymentMethods: document.getElementById('paymentMethods'),
    confirmPurchase: document.getElementById('confirmPurchase')
};

let allTrainers = [];
let currentPackage = null;
let selectedPaymentMethod = null;

async function fetchData(url) {
    try {
        const response = await fetch(`${API_BASE}${url}`);
        if (!response.ok) throw new Error('Network response was not ok');
        return await response.json();
    } catch (error) {
        console.error('Fetch error:', error);
        showToast('Veri yuklenirken hata olustu', 'error');
        return null;
    }
}

async function postDataWithAuth(url, data) {
    try {
        const token = localStorage.getItem('token');
        const response = await fetch(`${API_BASE}${url}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify(data)
        });
        if (!response.ok) {
            let errorMsg = 'Bir hata olustu';
            try {
                const errorData = await response.json();
                errorMsg = errorData.message || errorData.error || JSON.stringify(errorData);
            } catch {
                errorMsg = `HTTP ${response.status}`;
            }
            throw new Error(errorMsg);
        }
        return await response.json();
    } catch (error) {
        console.error('Post error:', error);
        showToast(error.message, 'error');
        return null;
    }
}

async function postData(url, data) {
    try {
        const response = await fetch(`${API_BASE}${url}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });
        if (!response.ok) {
            let errorMsg = 'Bir hata olustu';
            try {
                const errorData = await response.json();
                errorMsg = errorData.message || errorData.error || JSON.stringify(errorData);
            } catch {
                try {
                    const text = await response.text();
                    errorMsg = text || `HTTP ${response.status}`;
                } catch {
                    errorMsg = `HTTP ${response.status} - ${response.statusText}`;
                }
            }
            throw new Error(errorMsg);
        }
        return await response.json();
    } catch (error) {
        console.error('Post error:', error);
        showToast(error.message, 'error');
        return null;
    }
}

function showToast(message, type = 'success') {
    const existing = document.querySelector('.toast');
    if (existing) existing.remove();

    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.textContent = message;
    document.body.appendChild(toast);

    setTimeout(() => toast.remove(), 3000);
}

function renderPackages(packages) {
    if (!packages || packages.length === 0) {
        elements.packagesGrid.innerHTML = '<div class="empty-state">Paket bulunamadi</div>';
        return;
    }

    elements.packagesGrid.innerHTML = packages.map(pkg => `
        <div class="package-card ${pkg.packageType === 'PLATINUM' ? 'featured' : ''}">
            <div class="package-name">${pkg.name}</div>
            <span class="package-type">${pkg.packageType}</span>
            <div class="package-price">${pkg.price.toLocaleString('tr-TR')} <span>TL / ${pkg.durationMonths} ay</span></div>
            <p class="package-description">${pkg.description}</p>
            <ul class="package-features">
                <li>${pkg.sessionCount} seans</li>
                <li>${pkg.hasPersonalTrainer ? 'Kisisel egitmen dahil' : 'Grup dersleri'}</li>
                <li>7/24 salon erisimi</li>
                <li>Dus ve soyunma odalari</li>
                <li>Ucretsiz otopark</li>
            </ul>
            <button class="btn btn-primary btn-block" onclick="openPurchaseModal(${pkg.id}, '${pkg.name}', ${pkg.price}, ${pkg.hasPersonalTrainer})">Paket Sec</button>
        </div>
    `).join('');
}

window.openPurchaseModal = async function(packageId, name, price, hasTrainer) {
    const token = localStorage.getItem('token');
    if (!token) {
        showToast('Paket satin almak icin once uye olmaniz gerekiyor!', 'error');
        openModal(elements.registerModal);
        return;
    }

    currentPackage = { id: packageId, name, price };
    selectedPaymentMethod = null;

    elements.purchasePackageName.textContent = name;
    elements.purchasePackagePrice.textContent = `${price.toLocaleString('tr-TR')} TL`;

    elements.trainerSelectGroup.style.display = hasTrainer ? 'block' : 'none';
    if (hasTrainer) {
        elements.purchaseTrainer.innerHTML = '<option value="">Egitmen Seciniz</option>';
        const trainers = await fetchData('/api/trainers');
        if (trainers) {
            trainers.forEach(t => {
                const opt = document.createElement('option');
                opt.value = t.id;
                opt.textContent = `${t.firstName} ${t.lastName} - ${t.specialization}`;
                elements.purchaseTrainer.appendChild(opt);
            });
        }
    }

    document.querySelectorAll('.payment-method-btn').forEach(btn => {
        btn.classList.remove('selected');
    });
    elements.confirmPurchase.disabled = true;

    openModal(elements.purchaseModal);
};

function renderTrainers(trainers) {
    if (!trainers || trainers.length === 0) {
        elements.trainersGrid.innerHTML = '<div class="empty-state">Egitmen bulunamadi</div>';
        return;
    }

    elements.trainersGrid.innerHTML = trainers.map(trainer => `
        <div class="trainer-card">
            <div class="trainer-name">${trainer.firstName} ${trainer.lastName}</div>
            <div class="trainer-specialization">${trainer.specialization}</div>
            <div class="trainer-meta">
                <span>${trainer.experienceYears} yil deneyim</span>
                <span>${trainer.gender === 'MALE' ? 'Erkek' : 'Kadin'}</span>
            </div>
            <span class="trainer-tag">${trainer.specialization}</span>
            <div class="trainer-rate">${trainer.hourlyRate.toLocaleString('tr-TR')} TL / saat</div>
        </div>
    `).join('');
}

function renderServices(services) {
    if (!services || services.length === 0) {
        elements.servicesGrid.innerHTML = '<div class="empty-state">Hizmet bulunamadi</div>';
        return;
    }

    elements.servicesGrid.innerHTML = services.map(service => `
        <div class="service-card">
            <div class="service-name">${service.name}</div>
            <p class="service-description">${service.description}</p>
            <div class="service-meta">
                <span>${service.durationMinutes} dk</span>
                <span>${service.price.toLocaleString('tr-TR')} TL</span>
            </div>
        </div>
    `).join('');
}

function filterTrainers() {
    const searchTerm = elements.trainerSearch.value.toLowerCase();
    const gender = elements.genderFilter.value;
    const specialization = elements.specializationFilter.value;

    let filtered = allTrainers;

    if (searchTerm) {
        filtered = filtered.filter(t =>
            t.firstName.toLowerCase().includes(searchTerm) ||
            t.lastName.toLowerCase().includes(searchTerm)
        );
    }

    if (gender) {
        filtered = filtered.filter(t => t.gender === gender);
    }

    if (specialization) {
        filtered = filtered.filter(t => t.specialization === specialization);
    }

    renderTrainers(filtered);
}

function openModal(modal) {
    modal.classList.add('active');
    document.body.style.overflow = 'hidden';
}

function closeModal(modal) {
    modal.classList.remove('active');
    document.body.style.overflow = '';
}

async function init() {
    elements.packagesGrid.innerHTML = '<div class="loading">Paketler yukleniyor...</div>';
    elements.trainersGrid.innerHTML = '<div class="loading">Egitmenler yukleniyor...</div>';
    elements.servicesGrid.innerHTML = '<div class="loading">Hizmetler yukleniyor...</div>';

    const packages = await fetchData('/api/membership-packages');
    if (packages) renderPackages(packages);

    allTrainers = await fetchData('/api/trainers');
    if (allTrainers) renderTrainers(allTrainers);

    const services = await fetchData('/api/services');
    if (services) renderServices(services);
}

elements.loginBtn.addEventListener('click', () => openModal(elements.loginModal));
elements.registerBtn.addEventListener('click', () => openModal(elements.registerModal));
elements.closeLogin.addEventListener('click', () => closeModal(elements.loginModal));
elements.closeRegister.addEventListener('click', () => closeModal(elements.registerModal));
elements.closePurchase.addEventListener('click', () => closeModal(elements.purchaseModal));

elements.purchaseModal.addEventListener('click', (e) => {
    if (e.target === elements.purchaseModal) closeModal(elements.purchaseModal);
});

document.querySelectorAll('.payment-method-btn').forEach(btn => {
    btn.addEventListener('click', () => {
        document.querySelectorAll('.payment-method-btn').forEach(b => b.classList.remove('selected'));
        btn.classList.add('selected');
        selectedPaymentMethod = btn.dataset.method;
        elements.confirmPurchase.disabled = false;
    });
});

elements.confirmPurchase.addEventListener('click', async () => {
    if (!selectedPaymentMethod || !currentPackage) return;

    const user = JSON.parse(localStorage.getItem('user') || '{}');
    if (!user.userId) {
        showToast('Kullanici bilgisi bulunamadi, lutfen tekrar giris yapin', 'error');
        return;
    }

    const payload = {
        amount: currentPackage.price,
        paymentMethod: selectedPaymentMethod,
        transactionId: 'TXN-' + Date.now(),
        userId: user.userId,
        membershipPackageId: currentPackage.id
    };

    const result = await postDataWithAuth('/api/payments', payload);
    if (result) {
        showToast('Odeme basariyla tamamlandi!');
        closeModal(elements.purchaseModal);
    }
});

elements.loginModal.addEventListener('click', (e) => {
    if (e.target === elements.loginModal) closeModal(elements.loginModal);
});

elements.registerModal.addEventListener('click', (e) => {
    if (e.target === elements.registerModal) closeModal(elements.registerModal);
});

elements.loginForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const data = {
        email: document.getElementById('loginEmail').value,
        password: document.getElementById('loginPassword').value
    };
    const result = await postData('/api/auth/login', data);
    if (result) {
        localStorage.setItem('token', result.token);
        localStorage.setItem('user', JSON.stringify(result));
        showToast('Giris basarili!');
        closeModal(elements.loginModal);
        updateUIForLoggedInUser(result);
    }
});

elements.registerForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const data = {
        firstName: document.getElementById('regFirstName').value,
        lastName: document.getElementById('regLastName').value,
        email: document.getElementById('regEmail').value,
        phone: document.getElementById('regPhone').value,
        gender: document.getElementById('regGender').value,
        password: document.getElementById('regPassword').value
    };
    const result = await postData('/api/auth/register', data);
    if (result) {
        localStorage.setItem('token', result.token);
        localStorage.setItem('user', JSON.stringify(result));
        showToast('Kayit basarili!');
        closeModal(elements.registerModal);
        updateUIForLoggedInUser(result);
    }
});

function updateUIForLoggedInUser(user) {
    elements.loginBtn.style.display = 'none';
    elements.registerBtn.textContent = `${user.firstName} ${user.lastName}`;
    elements.registerBtn.onclick = () => {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        location.reload();
    };
}

elements.applyFilters.addEventListener('click', filterTrainers);
elements.trainerSearch.addEventListener('input', filterTrainers);

elements.mobileMenuBtn.addEventListener('click', () => {
    elements.mobileMenu.classList.toggle('active');
});

document.querySelectorAll('.mobile-link').forEach(link => {
    link.addEventListener('click', () => {
        elements.mobileMenu.classList.remove('active');
    });
});

const savedUser = localStorage.getItem('user');
if (savedUser) {
    try {
        const user = JSON.parse(savedUser);
        updateUIForLoggedInUser(user);
    } catch (e) {
        localStorage.removeItem('user');
        localStorage.removeItem('token');
    }
}

init();
