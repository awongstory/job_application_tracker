import apiClient from './apiClient';
import type { Application } from '../types/Application';

export const appService = {
  getAllApplications: async (): Promise<Application[]> => {
    const { data } = await apiClient.get("/applications");
    return data;
  },

  getApplicationById: async(applicationId: number): Promise<Application | null> => {
    const { data } = await apiClient.get(`/applications/${applicationId}`);
    return data;
  },

  getApplicationsByStatus: async (statusId): Promise<Application[]> => {
    const { data } = await apiClient.get(`/applications/status/${statusId}`);
    return data;
  },

  saveApplication: async (appPayload: Application, resumeFile?: File | null): Promise<Application> => {
    const formData = new FormData();
    formData.append('applicationDto', new Blob([JSON.stringify(appPayload)], { type: 'application/json' }));
    if (resumeFile) {
      formData.append('resumeFile', resumeFile);
    }
    const { data } = await apiClient.post(`/applications`, formData);
    return data;
  },

  deleteApplication: async(appId) => {
    const { data } = await apiClient.delete(`/applications`,
      { params : { applicationId: appId }
      });
    return data;
  }

}