package capstonecrm10.service;

import java.util.List;

import capstonecrm10.entity.Status;
import capstonecrm10.repository.StatusRepository;

public class StatusService {
    private final StatusRepository statusRepository = new StatusRepository();

    public List<Status> getAllStatus() {
        return statusRepository.findAllStatus();
    }
}
