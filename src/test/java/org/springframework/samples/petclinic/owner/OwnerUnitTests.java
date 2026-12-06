
package org.springframework.samples.petclinic.owner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link Owner} and {@link Pet}.
 */
class OwnerUnitTests {

	@Test
	void testOwnerAndPetOperations() {
		Owner owner = new Owner();
		owner.setFirstName("Ahmed");
		owner.setLastName("Ben Ali");
		owner.setAddress("12 Rue de la Liberte");
		owner.setCity("Tunis");
		owner.setTelephone("2212345678");

		PetType dogType = new PetType();
		dogType.setName("Dog");

		Pet pet = new Pet();
		pet.setId(1);
		pet.setName("Rex");
		pet.setType(dogType);
		pet.setBirthDate(LocalDate.of(2022, 5, 10));

		owner.addPet(pet);

		Visit visit = new Visit();
		visit.setDescription("Vaccination annuelle");
		owner.addVisit(1, visit);

		assertEquals("Ahmed", owner.getFirstName());
		assertEquals("Tunis", owner.getCity());
		assertEquals(1, owner.getPets().size());
		assertNotNull(owner.getPet("Rex"));
		assertNotNull(owner.getPet(1));
		assertNull(owner.getPet("Max"));
		assertEquals(1, pet.getVisits().size());
	}

}
