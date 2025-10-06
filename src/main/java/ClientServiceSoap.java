import stub.Eleve;
import stub.EtudiantWebService;
import stub.ServiceWeb;

import java.util.List;

public class ClientServiceSoap {
    public static void main(String[] args) {
        EtudiantWebService wsdl = new ServiceWeb().getEtudiantWebServicePort();
        List<Eleve> liste = wsdl.listStudents();
        liste.forEach(elm -> {
            System.out.println(elm.getNom()
                    + "----" + elm.getPrenom());
        });
    }
}