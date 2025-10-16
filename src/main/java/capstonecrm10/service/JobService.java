package capstonecrm10.service;

import java.util.List;

import capstonecrm10.entity.Jobs;
import capstonecrm10.repository.JobRepository;

public class JobService {
	private JobRepository groupWorkRepository = new JobRepository();

	public List<Jobs> getAllJob() {
        return groupWorkRepository.findAll();
    }

    public boolean addJob(Jobs job) {
        return groupWorkRepository.insert(job);
    }

    public boolean updateJob(Jobs job) {
        return groupWorkRepository.update(job);
    }

    public boolean deleteJob(int id) {
        return groupWorkRepository.delete(id);
    }

    public Jobs getJobById(int id) {
        return groupWorkRepository.findById(id);
    }
}
