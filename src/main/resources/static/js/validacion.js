(function () {
  const form = document.getElementById('orderForm');
  if (!form) return;

  const errorsEl = document.getElementById('formErrors');
  const dialog = document.getElementById('successDialog');

  const fields = Object.fromEntries(
    ['nombre', 'email', 'cantidad'].map(id => [
      id,
      { el: document.getElementById(id), label: { nombre: 'Nombre completo', email: 'Correo electronico', cantidad: 'Cantidad' }[id] }
    ])
  );

  function validate() {
    const errors = [];

    if (!fields.nombre.el.value.trim()) {
      errors.push('El campo "' + fields.nombre.label + '" es obligatorio.');
    }

    const emailVal = fields.email.el.value.trim();
    if (!emailVal) {
      errors.push('El campo "' + fields.email.label + '" es obligatorio.');
    } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(emailVal)) {
      errors.push('Ingrese un correo electronico valido.');
    }

    const cantVal = parseInt(fields.cantidad.el.value, 10);
    if (!cantVal || cantVal < 1) {
      errors.push('La cantidad debe ser al menos 1.');
    } else if (fields.cantidad.el.max && cantVal > parseInt(fields.cantidad.el.max, 10)) {
      errors.push('La cantidad no puede superar el stock disponible (' + fields.cantidad.el.max + ').');
    }

    return errors;
  }

  function showErrors(errors) {
    errorsEl.textContent = errors.join(' ');
    errorsEl.style.display = 'block';
    errorsEl.scrollIntoView({ behavior: 'smooth', block: 'center' });
  }

  function openPopup(data) {
    document.getElementById('popupNombre').textContent = data.nombre;
    document.getElementById('popupEmail').textContent = data.email;
    document.getElementById('popupProducto').textContent = data.producto;
    document.getElementById('popupCantidad').textContent = data.cantidad;
    const commentRow = document.getElementById('popupComentarioRow');
    if (data.comentario) {
      document.getElementById('popupComentario').textContent = data.comentario;
      commentRow.style.display = '';
    } else {
      commentRow.style.display = 'none';
    }
    dialog.showModal();
  }

  form.addEventListener('submit', async function (e) {
    const errors = validate();
    if (errors.length > 0) {
      e.preventDefault();
      showErrors(errors);
      return;
    }

    e.preventDefault();

    const data = new FormData(form);
    data.append('ajax', 'true');

    errorsEl.style.display = 'none';

    try {
      const res = await fetch(form.action, {
        method: 'POST',
        body: data
      });

      if (!res.ok) throw new Error('Error en el servidor');

      const json = await res.json();
      openPopup(json);
    } catch (err) {
      errorsEl.textContent = 'Ocurrio un error al enviar la solicitud. Intente nuevamente.';
      errorsEl.style.display = 'block';
    }
  });

  Object.values(fields).forEach(f => {
    f.el.addEventListener('input', () => { errorsEl.style.display = 'none'; });
  });

  document.getElementById('popupClose').addEventListener('click', () => {
    dialog.close();
    window.location.href = form.querySelector('input[name="productoId"]')
      ? '/productos/' + form.querySelector('input[name="productoId"]').value
      : '/productos';
  });
})();
