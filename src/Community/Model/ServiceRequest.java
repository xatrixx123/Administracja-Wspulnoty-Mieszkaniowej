package Community.Model;

import Community.Enums.RequestType;

public class ServiceRequest {

    private RequestType requestType;
    private boolean resolved;

    public ServiceRequest(RequestType requestType) {
        if (requestType == null) {
            throw new IllegalArgumentException();
        }
        this.requestType = requestType;
        this.resolved = false;
    }

    public void resolve() {
        resolved = true;
    }
}
