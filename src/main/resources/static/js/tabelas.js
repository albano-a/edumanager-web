(function () {
    function normalizar(s) {
        return s.normalize('NFD').replace(/[̀-ͯ]/g, '').toLowerCase();
    }

    function filtrar(tabela, termo) {
        var t = normalizar(termo.trim());
        var linhas = tabela.querySelectorAll('tbody tr[data-linha]');
        var visiveis = 0;
        linhas.forEach(function (tr) {
            var ok = t === '' || normalizar(tr.textContent).indexOf(t) !== -1;
            tr.style.display = ok ? '' : 'none';
            if (ok) {
                visiveis++;
            }
        });
        var vazio = tabela.querySelector('tr.sem-resultado');
        if (vazio) {
            vazio.style.display = visiveis === 0 ? '' : 'none';
        }
    }

    function ordenar(tabela, indice, asc) {
        var corpo = tabela.querySelector('tbody');
        var linhas = Array.prototype.slice.call(corpo.querySelectorAll('tr[data-linha]'));
        linhas.sort(function (a, b) {
            var x = a.children[indice].textContent.trim();
            var y = b.children[indice].textContent.trim();
            var nx = Number(x.replace(',', '.'));
            var ny = Number(y.replace(',', '.'));
            var r = (!isNaN(nx) && !isNaN(ny) && x !== '' && y !== '')
                ? nx - ny
                : x.localeCompare(y, 'pt-BR', { sensitivity: 'base' });
            return asc ? r : -r;
        });
        linhas.forEach(function (l) {
            corpo.appendChild(l);
        });
    }

    function dialogo(texto, aoConfirmar) {
        var fundo = document.createElement('div');
        fundo.className = 'dialogo-fundo aberto';
        fundo.innerHTML = '<div class="dialogo" role="dialog" aria-modal="true"><p></p>' +
            '<div class="rodape-form"><button type="button" class="secundario" data-nao>Cancelar</button>' +
            '<button type="button" class="perigo" data-sim>Excluir</button></div></div>';
        fundo.querySelector('p').textContent = texto;
        document.body.appendChild(fundo);
        function fechar() {
            document.body.removeChild(fundo);
        }
        fundo.querySelector('[data-nao]').addEventListener('click', fechar);
        fundo.querySelector('[data-sim]').addEventListener('click', function () {
            fechar();
            aoConfirmar();
        });
        fundo.addEventListener('click', function (ev) {
            if (ev.target === fundo) {
                fechar();
            }
        });
        fundo.querySelector('[data-nao]').focus();
    }

    function avisoTopo(texto) {
        var main = document.querySelector('main');
        var a = document.querySelector('.aviso[data-dinamico]');
        if (!a) {
            a = document.createElement('div');
            a.setAttribute('data-dinamico', '');
            main.insertBefore(a, main.children[1] || null);
        }
        a.className = 'aviso ok';
        a.textContent = texto;
        a.setAttribute('data-dinamico', '');
    }

    document.addEventListener('DOMContentLoaded', function () {
        document.querySelectorAll('input[data-filtro]').forEach(function (inp) {
            var tabela = document.querySelector(inp.getAttribute('data-filtro'));
            inp.addEventListener('input', function () {
                filtrar(tabela, inp.value);
            });
        });

        document.querySelectorAll('table[data-ordenavel] th[data-ordenar]').forEach(function (th) {
            var asc = true;
            th.style.cursor = 'pointer';
            th.title = 'Clique para ordenar';
            th.addEventListener('click', function () {
                var tabela = th.closest('table');
                ordenar(tabela, Array.prototype.indexOf.call(th.parentNode.children, th), asc);
                asc = !asc;
            });
        });

        document.querySelectorAll('[data-confirmar]').forEach(function (el) {
            el.addEventListener('click', function (ev) {
                ev.preventDefault();
                var form = el.closest('form');
                dialogo(el.getAttribute('data-confirmar'), function () {
                    if (form && form.hasAttribute('data-prototipo')) {
                        var tr = el.closest('tr');
                        if (tr) {
                            tr.parentNode.removeChild(tr);
                        }
                        avisoTopo('Registro excluído. No protótipo nada é enviado ao servidor.');
                    } else if (form) {
                        form.submit();
                    } else if (el.href) {
                        window.location = el.href;
                    }
                });
            });
        });

        document.querySelectorAll('.aviso[data-some]').forEach(function (a) {
            setTimeout(function () {
                a.style.display = 'none';
            }, 6000);
        });
    });
})();
