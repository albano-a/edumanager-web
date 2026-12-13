(function () {
    function hoje() {
        var d = new Date();
        var m = String(d.getMonth() + 1).padStart(2, '0');
        var dia = String(d.getDate()).padStart(2, '0');
        return d.getFullYear() + '-' + m + '-' + dia;
    }

    var regras = {
        obrigatorio: function (v) {
            return v.trim() !== '' || 'Campo obrigatório.';
        },
        minimo: function (v, n) {
            return v.trim() === '' || v.trim().length >= Number(n) || 'Informe ao menos ' + n + ' caracteres.';
        },
        cpf: function (v) {
            return v === '' || /^\d{11}$/.test(v) || 'CPF deve ter 11 dígitos.';
        },
        telefone: function (v) {
            return v === '' || /^\d{10,11}$/.test(v) || 'Telefone deve ter 10 ou 11 dígitos.';
        },
        passado: function (v) {
            return v === '' || v <= hoje() || 'A data não pode estar no futuro.';
        },
        ano1900: function (v) {
            return v === '' || v >= '1900-01-01' || 'Data inválida.';
        },
        inteiropositivo: function (v) {
            return v === '' || /^[1-9]\d*$/.test(v) || 'Informe um número inteiro maior que zero.';
        },
        nota: function (v) {
            if (v === '') {
                return true;
            }
            var n = Number(v.replace(',', '.'));
            return (!isNaN(n) && n >= 0 && n <= 10) || 'A nota deve estar entre 0 e 10.';
        }
    };

    function validarCampo(campo) {
        var caixa = campo.closest('.campo');
        var msg = caixa.querySelector('.erro-campo');
        var lista = (campo.getAttribute('data-regras') || '').split(/\s+/).filter(Boolean);
        var erro = '';
        for (var i = 0; i < lista.length; i++) {
            var partes = lista[i].split(':');
            var fn = regras[partes[0]];
            if (!fn) {
                continue;
            }
            var r = fn(campo.value, partes[1]);
            if (r !== true) {
                erro = r;
                break;
            }
        }
        caixa.classList.toggle('invalido', erro !== '');
        if (msg) {
            msg.textContent = erro;
        }
        return erro === '';
    }

    function mostrarAviso(form, tipo, texto) {
        var a = document.querySelector('.aviso[data-dinamico]');
        if (!a) {
            a = document.createElement('div');
            a.setAttribute('data-dinamico', '');
            form.parentNode.insertBefore(a, form);
        }
        a.className = 'aviso ' + tipo;
        a.textContent = texto;
        a.setAttribute('data-dinamico', '');
    }

    function iniciar(form) {
        var campos = form.querySelectorAll('[data-regras]');
        campos.forEach(function (c) {
            c.addEventListener('blur', function () {
                validarCampo(c);
            });
            c.addEventListener('input', function () {
                if (c.closest('.campo').classList.contains('invalido')) {
                    validarCampo(c);
                }
            });
        });
        form.addEventListener('submit', function (ev) {
            var ok = true;
            var primeiro = null;
            campos.forEach(function (c) {
                if (!validarCampo(c)) {
                    ok = false;
                    primeiro = primeiro || c;
                }
            });
            if (!ok) {
                ev.preventDefault();
                primeiro.focus();
                return;
            }
            if (form.hasAttribute('data-prototipo')) {
                ev.preventDefault();
                mostrarAviso(form, 'ok', 'Dados válidos. No protótipo nada é enviado ao servidor.');
            }
        });
    }

    document.addEventListener('DOMContentLoaded', function () {
        document.querySelectorAll('form[data-validar]').forEach(iniciar);
    });

    window.EduValidacao = { regras: regras, validarCampo: validarCampo };
})();
