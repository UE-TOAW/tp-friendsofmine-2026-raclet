package friendsofmine.m2;

import friendsofmine.m2.services.ActiviteService;
import friendsofmine.m2.controllers.ActiviteController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ActiviteControllerTest {

    @Mock
    private ActiviteService activiteService;

    private ActiviteController activiteController;

    @BeforeEach
    public void setUp() {
        activiteController = new ActiviteController(activiteService);
    }

    @Test
    public void testControllerDelegationToService() {
        // when: on récupère dans le contrôleur la liste des activités
        activiteController.findAllActivitesWithResponsable();

        // then: la requête est traitée par le service correspondant
        verify(activiteService).findAllActivites();
    }


}
