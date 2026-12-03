import { createNewApplication, type Application } from '../types/Application';
import { useState } from 'react';
import { STATUS_OPTIONS } from '../types/Status';
import { METHOD } from '../types/Method';
import { appService } from '../services/appService';
import './AddNew.css';

interface AddNewApplicationProps {
	onCreated: (application: Application) => void;
}

export function AddNewApplication() {
	const [form, setForm] = useState<Application>(createNewApplication());
	const [resumeFile, setResumeFile] = useState<File | null>(null);
	const [resumeInputKey, setResumeInputKey] = useState(0);
	const [submitting, setSubmitting] = useState(false);
	const [error, setError] = useState<string | null>(null);
	const [success, setSuccess] = useState(false);

	function handleChange<K extends keyof Application>(field: K, value: Application[K]): void {
		setForm((prev) => ({ ...prev, [field]: value }));
		setSuccess(false);
	}

	function handleNoteChange(noteText: string) {
		setForm((prev) => ({
			...prev,
			note: noteText.trim() === '' ? null : { noteId: prev.note?.noteId ?? 0, noteText },
		}));
	}

	async function handleSubmit(event: React.FormEvent<HTMLFormElement>) {
		event.preventDefault();
		setSubmitting(true);
		setError(null);
		try {
			await appService.saveApplication(form, resumeFile);
			setSuccess(true);
			setForm(createNewApplication());
			setResumeFile(null);
			setResumeInputKey((key) => key + 1);
		} catch (error) {
			setError(error instanceof Error ? error.message : 'Failed to save application');
		} finally {
			setSubmitting(false);
		}
	}

	return (
		<div className="content">
			<div className="header-box">Add New Entry</div>
			<form onSubmit={handleSubmit} className="form-grid">
				<div className="row-grid">
					<label>Date Applied</label>
					<input
						type="date"
						required
						value={form.date}
						onChange={(e) => handleChange('date', e.target.value)}
					/>
				</div>

				<div className="row-grid">
					<label htmlFor="companyName">
						Company Name
					</label>
					<input
						required
						value={form.companyName}
						onChange={(e) => handleChange('companyName', e.target.value)}
					/>
				</div>

				<div className="row-grid">
					<label>Job Title</label>
					<input
						required
						value={form.jobTitle}
						onChange={(e) => handleChange('jobTitle', e.target.value)}
					/>
				</div>

				<div className="row-grid">
					<label>Method</label>
					<select value={form.method}
									onChange={(e) => handleChange('method', e.target.value)}
					>
						{Object.values(METHOD).map((status) => (
							<option key={status} value={status}>{ status }</option>
						))}
					</select>
				</div>

				<div className="row-grid">
					<label>Years of Experience Required</label>
					<input
						type="number"
						min={0}
						value={form.yearsOfExperience ?? ''}
						onChange={(e) =>
							handleChange('yearsOfExperience', e.target.value === '' ? null : Number(e.target.value))
						}
					/>
				</div>

				<div className="row-grid">
					<label>Minimum Comp</label>
					<input
						value={form.minPay}
						onChange={(e) => handleChange('minPay', e.target.value)}
						placeholder="e.g. 100"
					/>
				</div>

				<div className="row-grid">
					<label>Maximum Comp</label>
					<input
						value={form.maxPay}
						onChange={(e) => handleChange('maxPay', e.target.value)}
						placeholder="e.g. 300"
					/>
				</div>

				<div className="row-grid">
					<label>Status</label>
					<select
						value={form.statusId}
						onChange={(e) => handleChange('statusId', Number(e.target.value))}
					>
						{STATUS_OPTIONS.map((opt) => (
							<option key={opt.value} value={opt.value}>
								{opt.label}
							</option>
						))}
					</select>
				</div>

				<div className="row-grid">
					<label>Posting Link</label>
					<input
						type="url"
						value={form.postingLink}
						onChange={(e) => handleChange('postingLink', e.target.value)}
					/>
				</div>

				<div className="row-grid">
					<label>Login Link</label>
					<input
						type="url"
						value={form.loginLink}
						onChange={(e) => handleChange('loginLink', e.target.value)}
					/>
				</div>

				<div className="row-grid">
					<label>Resume</label>
					<input
						key={resumeInputKey}
						type="file"
						accept="application/pdf,.pdf"
						onChange={(e) => setResumeFile(e.target.files?.[0] ?? null)}
					/>
				</div>

				<div className="row-grid">
					<label>Note</label>
					<textarea
						type="text"
						value={form.note?.noteText?? ''}
						onChange={(e) => handleNoteChange(e.target.value)}
					/>
				</div>


				<div className="bottom-message">
					<p style={{ color: success ? 'green' : 'red' }}>
						{ success ? 'Entry saved.' : error }
					</p>
				</div>

				<div className="center-justify">
					<button type="submit" disabled={submitting}>
						{submitting ? 'Saving...' : 'Save Entry'}
					</button>
				</div>
			</form>
		</div>
	);
}

export default AddNewApplication;