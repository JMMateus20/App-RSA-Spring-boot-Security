package com.springboot.jumateus.users_backend.auth;

import io.jsonwebtoken.Jwts;

import javax.crypto.SecretKey;

public class TokenJwtConfig {


    public static final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();
    public static final String HEADER_AUTHORIZATION="Authorization";
    public static final String CONTENT_TYPE="application/json";

    public static final String privateRSAKey = "-----BEGIN PRIVATE KEY-----\n" +
            "MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQDuqmLJ8OjBRUHZ\n" +
            "HOp4nJWbHXThy2QbjGrzSvySXW1IXHkyRrWqdJk6bxuVqF8M4NW7gWUw7U55o/r5\n" +
            "EO7eW9BRxZjI5AdOBBGt/eoyzdk6FstFiNjkM0NTDSbRsKqasFHPtb7iu3XdQ2ub\n" +
            "hOvM+Uvk++/B/7rc+MPfVwncJqZSb/Ggv/P3TfUUMZprPLJ5Dl8W6Do08ovYVUbR\n" +
            "d5Jc7wmncFaWDKAi6kjT49GF08ZG6qxajNlAK5m9tBWSVOKIG3PLla1PUcszAIcI\n" +
            "x/g1SkPxNG3Ctnm+RNYFbF4U8R5yDCWTvbXmfrl/q8k5+2jX8SpjFB/9ZWlJ83AC\n" +
            "nPvRhvh/AgMBAAECggEATI3HuUm2hwPtjrQ5O23SiRpGOwTv++wrBBYJ9PLV0m+j\n" +
            "Cm7m56GV4snv2a3Tq0BVHltvd2WvFdJ09r4pOJbPt+L/UnTeKPaiKyK2pAwmQP09\n" +
            "v3SZSX1t+25NBNa7qnmjDFKaQ4To1gvBsPVOY4WVhAIR0jLyn92FipaTGZQmJmuW\n" +
            "R4JSVdSGUxmln3pQzXQCrO3ILkBgzgG0Jv1dMx2xb6mKsSBxMtIo6UUzsUgahza0\n" +
            "pJgIxNoiBnaZlWSQi8288uvCVNkY6wGiwDIFsSbjx7voCAmJpbpon4/X8IYkRSxR\n" +
            "YTzzyYiSGCDD67IQdnNQD4EBi+dcpejjTj2q2bPwyQKBgQD7gXJOX7+9LkcIUcSF\n" +
            "3IYrmPei+vBVFedxxkSaIucVK/8IWUQ3XsYBqE+nBlSj3oPb8LIoIIkAdT+WZiSc\n" +
            "nT5ICB1BGkrTwKg7N1Uaevv0kAkH8N65NxhnH/HXZ9PoCO1DrylhYmq5nvIfhGrL\n" +
            "0qESgV1IeYCO2VKUaxoZ3tSnhwKBgQDy7jNKGMcw96EqQABbhiIDj1+GY90edzxe\n" +
            "iYV5LHv+Fhj0uI75SqS5BGaXG5jImnNMXqqmvLPD4WpYiClCYy3grAmRvQtURCQR\n" +
            "USsXHt7y+KljX2MN1j0VE+6Zyo2vXvaN5PcOk+rXpsWVqJuQyBvi0whnSKYpBwUt\n" +
            "doiWPrn1SQKBgATOAEUHBz6x96FtDngQMm/6yCBQ8u5tMLK3uu/G4utAn+qk6ey0\n" +
            "3suBT6Q9Nri6s4IsIvspQ/TCSKiy4tgrGNl/bi+kNPG+qHgZIoMS/mU5qzJ/o4Ge\n" +
            "T9UIgzI+RYoVQZMdcYjuvGM3aiC4AuJJ79HOrt2HlLEl7bHwKdt8qktZAoGAR6If\n" +
            "s6C8096hQnEe6d4Sl5Qmad12rW4hegr5NbL9WP4xG7B0UGRHUFtQ2QwFMFoC16ku\n" +
            "jv4j0AXfMv3rlKzkMVTpeXUSKyXwsL6Lg0TSHzld0XSmI8Vhu55mBClrQCQzdcHn\n" +
            "bAAIBtEhgDD4tmebeXYbC0Gr5Xsxdqd2PT9/3CkCgYALGG3CO2S8HgeEfU/tSPIR\n" +
            "5yg2yBY4PrHJ3dtj/1jaywvdVaMLKUiBGoT/Q8g8Z5rd5DHQSQMkiwvB19K+Z1KV\n" +
            "IKVdKlojDeRorKT03AQmG8a36byFg8f8BAenYPcMPPnfgUhuAYglOXL11l3jMKet\n" +
            "afE0JCCRwxXOJILgJG/PTA==\n" +
            "-----END PRIVATE KEY-----";

    public static final String publicRSAKey = "-----BEGIN PUBLIC KEY-----\n" +
            "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA7qpiyfDowUVB2RzqeJyV\n" +
            "mx104ctkG4xq80r8kl1tSFx5Mka1qnSZOm8blahfDODVu4FlMO1OeaP6+RDu3lvQ\n" +
            "UcWYyOQHTgQRrf3qMs3ZOhbLRYjY5DNDUw0m0bCqmrBRz7W+4rt13UNrm4TrzPlL\n" +
            "5Pvvwf+63PjD31cJ3CamUm/xoL/z9031FDGaazyyeQ5fFug6NPKL2FVG0XeSXO8J\n" +
            "p3BWlgygIupI0+PRhdPGRuqsWozZQCuZvbQVklTiiBtzy5WtT1HLMwCHCMf4NUpD\n" +
            "8TRtwrZ5vkTWBWxeFPEecgwlk7215n65f6vJOfto1/EqYxQf/WVpSfNwApz70Yb4\n" +
            "fwIDAQAB\n" +
            "-----END PUBLIC KEY-----";
}
