package ru.samanas.university.utils.XmlWriter;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

import java.io.File;

public class XmlWriter {

    public static void write(Object obj, String fileName) {

        try {
            JAXBContext context = JAXBContext.newInstance(obj.getClass());
            Marshaller marshaller = context.createMarshaller();

            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(obj, new File(fileName));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}