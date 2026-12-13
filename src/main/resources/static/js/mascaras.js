(function () {
    function somenteDigitos(el) {
        var antes = el.value;
        var depois = antes.replace(/\D/g, '');
        var max = Number(el.getAttribute('data-max-digitos')) || 0;
        if (max > 0) {
            depois = depois.slice(0, max);
        }
        if (antes !== depois) {
            el.value = depois;
        }
    }

    function normalizarNota(el) {
        el.value = el.value.replace(',', '.');
    }

    document.addEventListener('DOMContentLoaded', function () {
        document.querySelectorAll('[data-digitos]').forEach(function (el) {
            el.addEventListener('input', function () {
                somenteDigitos(el);
            });
        });
        document.querySelectorAll('[data-decimal]').forEach(function (el) {
            el.addEventListener('blur', function () {
                normalizarNota(el);
            });
        });
    });
})();
