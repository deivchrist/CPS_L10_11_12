package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Owner;
import org.springframework.transaction.annotation.Transactional;
import com.tecsup.petclinic.exceptions.OwnerNotFoundException;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;


@SpringBootTest
@Transactional
public class OwnerServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(OwnerServiceTest.class);

    @Autowired
    private OwnerService ownerService;

    /**
     * Prueba para crear un Owner
     */
    @Test
    public void testCreateOwner() {
        String firstName = "John";
        String lastName = "Doe";
        String address = "123 Main St";
        String city = "Anytown";
        String telephone = "1234567890";

        Owner newOwner = new Owner(firstName, lastName, address, city, telephone);
        Owner createdOwner = ownerService.create(newOwner);

        logger.info("Created Owner: " + createdOwner);

        assertThat(createdOwner.getId(), notNullValue());
        assertThat(createdOwner.getFirstName(), is(firstName));
        assertThat(createdOwner.getLastName(), is(lastName));
    }

    /**
     * Prueba para buscar un Owner por ID
     */
    @Test
    public void testFindOwnerById() {
        Integer ID = 1;
        String EXPECTED_NAME = "George";
        try {
            Owner owner = ownerService.findById(ID);
            assertThat(owner.getFirstName(), is(EXPECTED_NAME));
            logger.info("Found Owner: " + owner);
        } catch (OwnerNotFoundException e) {
            fail(e.getMessage());
        }
    }

    /**
     * Prueba para eliminar un Owner
     */
    @Test
    public void testDeleteOwner() {
        Owner ownerToDelete = new Owner("Jane", "Smith", "456 Oak Ave", "Somecity", "0987654321");
        Owner createdOwner = ownerService.create(ownerToDelete);
        Integer id = createdOwner.getId();

        try {
            ownerService.delete(id);
        } catch (OwnerNotFoundException e) {
            fail(e.getMessage());
        }

        assertThrows(OwnerNotFoundException.class, () -> {
            ownerService.findById(id);
        });
    }

    /**
     * Prueba para actualizar un Owner
     */
    @Test
    public void testUpdateOwner() {
        Owner ownerToUpdate = new Owner("Initial", "Name", "Old Address", "Old City", "11111");
        Owner createdOwner = ownerService.create(ownerToUpdate);
        Integer id = createdOwner.getId();

        String newFirstName = "Updated";
        String newLastName = "Name";
        createdOwner.setFirstName(newFirstName);
        createdOwner.setLastName(newLastName);

        Owner updatedOwner = ownerService.update(createdOwner);

        assertThat(updatedOwner.getFirstName(), is(newFirstName));
        assertThat(updatedOwner.getLastName(), is(newLastName));
        logger.info("Updated Owner: " + updatedOwner);
    }

}