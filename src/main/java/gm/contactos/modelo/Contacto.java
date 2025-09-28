package gm.contactos.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contactos") // 👈 tabla en plural
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Contacto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // 👈 nombre exacto en la BD
    Integer idContacto;

    @Column(name = "nombre")
    String nombre;

    @Column(name = "celular")
    String celular;

    @Column(name = "email")
    String email;
}
