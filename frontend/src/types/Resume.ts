export interface Resume {
	resumeId: number;
	label: string;
	fileName: string;
	storedPath: string;
}

export function createNewResume(): Resume {
	return {
		resumeId: 0,
		label: '',
		fileName: '',
		storedPath: ''
	}
}