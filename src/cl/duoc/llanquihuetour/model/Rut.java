package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.RutInvalidoException;

public class Rut {

    /**
     * En la clase rut validamos con RutInvalidoException
     * 1. Que no este vacio
     * 2. Que tenga el guion
     * 3. Que el numero tenga 7 u 8 digitos y que sean solo digitos
     * 4. Que el digito verificador sea de 0 a 9 y K.
     */

    private String numero;
    private String digitoVerificador;

    public Rut(String rutTexto) throws RutInvalidoException {
        if (rutTexto == null || rutTexto.trim().isEmpty()) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }


        String limpio = rutTexto.replace(".", "").replace(" ", "");


        String[] partes = limpio.split("-");
        if (partes.length != 2) {
            throw new RutInvalidoException("El RUT debe tener un guion. Ejemplo: 12345678-9");
        }

        String num = partes[0];
        String digito = partes[1].toUpperCase();


        if (num.length() < 7 || num.length() > 8) {
            throw new RutInvalidoException("El número del RUT debe tener 7 u 8 dígitos.");
        }


        try {
            Integer.parseInt(num);
        } catch (NumberFormatException e) {
            throw new RutInvalidoException("El número del RUT solo puede contener dígitos.");
        }


        if (digito.length() != 1 || !"0123456789K".contains(digito)) {
            throw new RutInvalidoException("El dígito verificador debe ser 0-9 o K.");
        }

        this.numero = num;
        this.digitoVerificador = digito;
    }

    public String getNumero() { return numero; }
    public String getDigitoVerificador() { return digitoVerificador; }

    @Override
    public String toString() {
        return numero + "-" + digitoVerificador;
    }
}

