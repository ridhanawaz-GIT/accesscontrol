package Access.example.access;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.naming.ldap.PagedResultsControl;
@Entity
@Getter
@Setter
@NoArgsConstructor@AllArgsConstructor
public class Accessor {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String name;
    private String role;
    private String email;
    private String password;

}
