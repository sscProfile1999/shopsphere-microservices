package com.shopsphere.common.context;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

// NOTE: Who is calling, for ONE HTTP request (request-scoped bean, like Razorpay's MerchantContext).
//       Filled by CurrentRequestContextFilter from the gateway's headers; everything else only reads it.
@Getter
@Setter
public class CurrentRequestContext {

    private UUID userId;
    private String userRole;
}
