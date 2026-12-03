export interface Resume {
	resumeId: number;

	fileName: string;
	filePath: string;
}

export function createNewResumeFile(): ResumeFile {
	return {
		resumeFileId: undefined,
		fileName: '',
		filePath: ''
	}
}