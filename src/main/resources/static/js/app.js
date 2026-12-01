// Small progressive enhancements. Every page also works without JavaScript.
document.addEventListener('DOMContentLoaded', () => {

    // Ask before deleting: <form data-confirm="Delete this?">
    document.querySelectorAll('form[data-confirm]').forEach(form => {
        form.addEventListener('submit', event => {
            if (!window.confirm(form.dataset.confirm)) {
                event.preventDefault();
            }
        });
    });

    // Show/hide a field with a checkbox: <input type="checkbox" data-toggle="#target">
    document.querySelectorAll('input[type=checkbox][data-toggle]').forEach(box => {
        const target = document.querySelector(box.dataset.toggle);
        if (!target) return;
        const sync = () => { target.hidden = !box.checked; };
        box.addEventListener('change', sync);
        sync();
    });

    // Recipe form: show the unit of the chosen ingredient, clear and add rows.
    const table = document.getElementById('ingredient-rows');
    if (table) {
        const body = table.querySelector('tbody');

        const showUnit = row => {
            const select = row.querySelector('.ingredient-select');
            const option = select.options[select.selectedIndex];
            row.querySelector('.unit-cell').textContent = (option && option.dataset.unit) || '—';
        };

        const wire = row => {
            row.querySelector('.ingredient-select').addEventListener('change', () => showUnit(row));
            row.querySelector('.remove-row').addEventListener('click', () => {
                row.querySelectorAll('input, select').forEach(el => { el.value = ''; });
                row.querySelectorAll('.field-error').forEach(el => { el.textContent = ''; });
                showUnit(row);
            });
            showUnit(row);
        };

        body.querySelectorAll('.ingredient-row').forEach(wire);

        document.getElementById('add-row').addEventListener('click', () => {
            const rows = body.querySelectorAll('.ingredient-row');
            const index = rows.length;
            const clone = rows[rows.length - 1].cloneNode(true);
            clone.querySelectorAll('[name]').forEach(el => {
                el.name = el.name.replace(/ingredients\[\d+]/, `ingredients[${index}]`);
                if (el.id) el.id = el.id.replace(/\d+/, index);
                el.value = '';
            });
            clone.querySelectorAll('.field-error').forEach(el => { el.textContent = ''; });
            body.appendChild(clone);
            wire(clone);
            clone.querySelector('.ingredient-select').focus();
        });
    }
});
