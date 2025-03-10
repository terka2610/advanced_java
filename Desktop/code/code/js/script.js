
const profileImg = document.getElementById('profile-img');


profileImg.addEventListener('mouseenter', () => {
    profileImg.style.transform = 'scale(1.1)';
});

profileImg.addEventListener('mouseleave', () => {
    profileImg.style.transform = 'scale(1)';
});