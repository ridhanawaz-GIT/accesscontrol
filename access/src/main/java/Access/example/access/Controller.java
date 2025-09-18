package Access.example.access;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

        @Autowired
        private PasswordEncoder encoder;

        @GetMapping("/employee/display")
        public String display(){
            return "display";
        }
        @GetMapping("/view")
        public String view(){
            return "view";
        }
        @GetMapping("/manager/encrypt")
        public String encrypt(){
            String name="access modifier";
            String en=encoder.encode(name);
            return en;
        }
    }
