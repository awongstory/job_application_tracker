import { type Note } from '../types/Note';
import { type Resume } from '../types/Resume';

export interface Application {
	applicationId: number;
	date: Date;
	companyName: string;
	method: string;
	jobTitle: string;
	yearsOfExperience: number | null;
	minPay: number | null;
	maxPay: number | null;
	statusId: number;
	postingLink: string;
	loginLink: string;
	note: Note | null;
	resume: Resume | null;
}

export function createNewApplication(): Application {
	return {
		applicationId: undefined,
		date: new Date().toISOString().split('T')[0],
		companyName: '',
		method: '',
		jobTitle: '',
		yearsOfExperience: undefined,
		minPay: undefined,
		maxPay: undefined,
		statusId: 1, // defaults to APPLIED
		postingLink: '',
		loginLink: '',
		note: null,
		resume: null
	};
}