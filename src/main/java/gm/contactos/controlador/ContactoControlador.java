package gm.contactos.controlador;

import gm.contactos.modelo.Contacto;
import gm.contactos.servicio.ContactoServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Controller
public class git --version
ContactoControlador {

    private static final Logger logger = LoggerFactory.getLogger(ContactoControlador.class);

    @Autowired
    private ContactoServicio contactoServicio;

    // Página principal con la lista de contactos
    @GetMapping("/")
    public String iniciar(ModelMap modelo) {
        List<Contacto> contactos = contactoServicio.listarContactos();
        contactos.forEach(contacto -> logger.info(contacto.toString()));
        // se pasa un objeto vacío para que el modal de agregar lo use con th:object
        modelo.put("contacto", new Contacto());
        modelo.put("contactos", contactos);
        return "index";
    }

    // Procesar formulario AGREGAR (modal)
    @PostMapping("/agregar")
    public String agregarContacto(@ModelAttribute("contacto") Contacto contacto) {
        contactoServicio.guardarContacto(contacto);
        logger.info("Contacto agregado: " + contacto);
        return "redirect:/"; // recarga la lista
    }

    // Procesar formulario EDITAR (modal)
    @PostMapping("/editar")
    public String editar(@ModelAttribute("contacto") Contacto contacto) {
        logger.info("Contacto actualizado: " + contacto);
        contactoServicio.guardarContacto(contacto);
        return "redirect:/"; // recarga la lista
    }

    // Eliminar contacto
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable(value = "id") int idContacto) {
        Contacto contacto = new Contacto();
        contacto.setIdContacto(idContacto);
        contactoServicio.eliminarContacto(contacto);
        logger.info("Contacto eliminado con id: " + idContacto);
        return "redirect:/"; // recarga la lista
    }
}
