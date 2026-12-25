package org.example.ecomorderservice.exceptions;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        if(response.status() == 404) {
            return new RuntimeException("Product not found");
        }
        else{
            return new RuntimeException("Generic Error: " + response.status());
        }
      }
    }

