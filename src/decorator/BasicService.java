package decorator;

import models.Service;

/**
 * Service de base (composant concret)
 */
public class BasicService implements ServiceComponent {
    private Service service;

    public BasicService(Service service) {
        this.service = service;
    }

    @Override
    public String getDescription() {
        return service.getName();
    }

    @Override
    public double getPrice() {
        return service.getPrice();
    }

    @Override
    public Service getService() {
        return service;
    }
}
