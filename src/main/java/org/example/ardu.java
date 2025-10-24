package org.example;

import com.fazecast.jSerialComm.*;

public class ardu {

    public static void main(String[] args) {
        // Configurar puerto serial
        SerialPort serialPort = SerialPort.getCommPort("COM9"); // Cambia al puerto correcto
        serialPort.setBaudRate(38400);
        serialPort.setNumDataBits(8);
        serialPort.setNumStopBits(1);
        serialPort.setParity(SerialPort.NO_PARITY);

        // Abrir puerto
        if (!serialPort.openPort()) {
            System.err.println("Error al abrir el puerto serial");
            return;
        }
        System.out.println("Conectado a " + serialPort.getSystemPortName());

        // Configurar listener para recibir datos
        serialPort.addDataListener(new SerialPortDataListener() {
            @Override
            public int getListeningEvents() { return SerialPort.LISTENING_EVENT_DATA_AVAILABLE; }

            @Override
            public void serialEvent(SerialPortEvent event) {
                if (event.getEventType() != SerialPort.LISTENING_EVENT_DATA_AVAILABLE) return;

                byte[] buffer = new byte[serialPort.bytesAvailable()];
                int numRead = serialPort.readBytes(buffer, buffer.length);
                String data = new String(buffer, 0, numRead);
                System.out.print("Respuesta: " + data);
            }
        });

        // Enviar comandos
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Comandos: 1=Encender, 0=Apagar, q=Salir");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            byte[] data = {'1'};

            if (input.equalsIgnoreCase("q")) break;

            if (input.equals("1") || input.equals("0")) {
                serialPort.writeBytes(data,1);
                System.out.println("Comando enviado: " + input);
            } else {
                System.out.println("Comando inválido. Usa 1 o 0");
            }
        }

        // Cerrar recursos
        scanner.close();
        serialPort.closePort();
        System.out.println("Programa terminado");
    }
}