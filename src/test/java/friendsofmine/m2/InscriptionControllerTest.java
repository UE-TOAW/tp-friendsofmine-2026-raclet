package friendsofmine.m2;

import friendsofmine.m2.controllers.InscriptionController;
import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Inscription;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.services.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InscriptionControllerTest {

    private InscriptionController inscriptionController;

    @Mock
    private UtilisateurService utilisateurService;

    @Mock
    private ActiviteService activiteService;

    @Mock
    private InscriptionService inscriptionService;

    @Mock
    private Utilisateur utilisateur;

    @Mock
    private Activite activite;

    @Mock
    private Inscription inscription;

    @BeforeEach
    public void setUp() {
        inscriptionController = new InscriptionController();
        inscriptionController.setActiviteService(activiteService);
        inscriptionController.setUtilisateurService(utilisateurService);
        inscriptionController.setInscriptionService(inscriptionService);
    }

    @Test
    public void testAddInscription() {
        // given
        when(utilisateurService.findUtilisateurById(1L))
                .thenReturn(utilisateur);

        when(activiteService.findActiviteById(2L))
                .thenReturn(activite);
        // when
        inscriptionController.addInscription(1L, 2L);
        // then
        verify(utilisateurService).findUtilisateurById(1L);
        verify(activiteService).findActiviteById(2L);
        verify(inscriptionService).saveInscription(any(Inscription.class));
    }

    @Test
    public void testRemoveInscription() {
        // when
        inscriptionController.deleteInscription(1L);
        // then
        verify(inscriptionService).deleteInscription(1L);
    }

}
