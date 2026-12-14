package com.shopsphere.common.context;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

@Getter
@Setter
public class CurrentRequestContext {

    private @Nullable UUID userId;
    private @Nullable String userRole;
    private @Nullable String requestId;
}
