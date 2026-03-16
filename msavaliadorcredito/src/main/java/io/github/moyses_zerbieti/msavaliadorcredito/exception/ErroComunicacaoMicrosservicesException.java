package io.github.moyses_zerbieti.msavaliadorcredito.exception;

public class ErroComunicacaoMicrosservicesException extends Exception{

    private  Integer status;

    public Integer getStatus() {
        return status;
    }

    public ErroComunicacaoMicrosservicesException(String msg, Integer status) {
        super(msg);
        this.status = status;
    }
}
