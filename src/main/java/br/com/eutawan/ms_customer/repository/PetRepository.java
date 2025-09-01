package br.com.eutawan.ms_customer.repository;

import br.com.eutawan.ms_customer.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

    @Query("""
            select case when count(c) > 0 then true else false end
                        from Pet p join p.customers c
                        where c.id = :id and p.name in :petsName
            """)
    boolean existsByPetFromCustomer(@Param("id") Long id, @Param("petsName") Set<String> petsName);



}
