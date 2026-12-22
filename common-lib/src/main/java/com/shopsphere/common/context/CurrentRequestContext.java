package com.shopsphere.common.context;

import lombok.Getter;
import lombok.Setter;

// NOTE: Who is calling, for ONE HTTP request (request-scoped bean, like Razorpay's MerchantContext).
//       Filled by CurrentRequestContextFilter from the gateway's headers; everything else only reads it.
//       userId is a Long because user ids are Long, like the course's User entity.
@Getter
@Setter
public class CurrentRequestContext {

    private Long userId;
    private String userRole;
}
