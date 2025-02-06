package com.pracazaliczeniowa.pracazaliczeniowa.bootstrap;

import com.pracazaliczeniowa.pracazaliczeniowa.model.Animal;
import com.pracazaliczeniowa.pracazaliczeniowa.model.Client;
import com.pracazaliczeniowa.pracazaliczeniowa.repositores.AnimalRepository;
import com.pracazaliczeniowa.pracazaliczeniowa.repositores.ClientRepository;
import com.pracazaliczeniowa.pracazaliczeniowa.services.AnimalService;
import com.pracazaliczeniowa.pracazaliczeniowa.services.ClientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class Bootstrap implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final AnimalRepository animalRepository;

    @Override
    public void run(String... args) throws Exception {
       createDefaultData();

    }

    @Transactional
    private void createDefaultData() {
        Client client= new Client();
        client.setEmail("ww@wp.pl");
        client.setFirstName("Wiktoria");
        client.setLastName("Wolska");
        client.setPhone("99212121");
        client.setPassword("Password1");
        Client savedClient=clientRepository.save(client);

        Animal animal1=new Animal();
        animal1.setImie("Figa");
        animal1.setGatunek("pies");
        animal1.setRasa("kundelek");
        animal1.setWiek(3);
        animal1.setKlient(savedClient);

        Animal animal2=new Animal();
        animal2.setImie("Klara");
        animal2.setGatunek("kot");
        animal2.setRasa("dachowiec");
        animal2.setWiek(1);
        animal2.setKlient(savedClient);

        Animal animal1saved=animalRepository.save(animal1);
        Animal animal2saved=animalRepository.save(animal2);

        savedClient.setZwierzeta(Arrays.asList(animal1saved,animal2saved));
        clientRepository.save(savedClient);

        Client client2= new Client();
        client2.setEmail("ww2@wp.pl");
        client2.setFirstName("Weronika");
        client2.setLastName("Wolska");
        client2.setPhone("9921212121");
        client2.setPassword("Password");
        Client savedClient2=clientRepository.save(client2);

        Animal animal12=new Animal();
        animal12.setImie("Figut");
        animal12.setGatunek("pies");
        animal12.setRasa("kundelek");
        animal12.setWiek(3);
        animal12.setKlient(savedClient2);

        Animal animal22=new Animal();
        animal22.setImie("Klarut");
        animal22.setGatunek("kot");
        animal22.setRasa("dachowiec");
        animal22.setWiek(1);
        animal22.setKlient(savedClient2);

        Animal animal12saved=animalRepository.save(animal12);
        Animal animal22saved=animalRepository.save(animal22);

        savedClient2.setZwierzeta(Arrays.asList(animal12saved,animal22saved));
        clientRepository.save(savedClient2);

    }
}
