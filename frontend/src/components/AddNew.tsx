import { createNewApplication, type Application } from '../types/Application';
import { useState } from 'react';
import { STATUS_OPTIONS } from '../types/Status';
import { METHOD } from '../types/Method';
import { appService } from '../services/appService';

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
		<div className="container mt-4">
			<div className="card shadow-sm">
				<div className="card-header bg-primary text-white">
					<h4 className="mb-0">Add New Entry</h4>
				</div>
				<div className="card-body">
					<form onSubmit={handleSubmit} className="row g-3">
						<div className="col-md-6">
							<label className="form-label">Date Applied</label>
							<input
								type="date"
								className="form-control"
								required
								value={form.date}
								onChange={(e) => handleChange('date', e.target.value)}
							/>
						</div>

						<div className="col-md-6">
							<label className="form-label">Company Name</label>
							<input
								className="form-control"
								required
								value={form.companyName}
								onChange={(e) => handleChange('companyName', e.target.value)}
							/>
						</div>

						<div className="col-md-6">
							<label className="form-label">Job Title</label>
							<input
								className="form-control"
								required
								value={form.jobTitle}
								onChange={(e) => handleChange('jobTitle', e.target.value)}
							/>
						</div>

						<div className="col-md-3">
							<label className="form-label">Method</label>
							<select
								className="form-select"
								value={form.method}
								onChange={(e) => handleChange('method', e.target.value)}
							>
								{Object.values(METHOD).map((status) => (
									<option key={status} value={status}>{ status }</option>
								))}
							</select>
						</div>

						<div className="col-md-3">
							<label className="form-label">Years of Experience Required</label>
							<input
								type="number"
								className="form-control"
								min={0}
								value={form.yearsOfExperience ?? ''}
								onChange={(e) =>
									handleChange('yearsOfExperience', e.target.value === '' ? null : Number(e.target.value))
								}
							/>
						</div>

						<div className="col-md-3">
							<label className="form-label">Minimum Comp</label>
							<input
								className="form-control"
								value={form.minPay}
								onChange={(e) => handleChange('minPay', e.target.value)}
								placeholder="e.g. 100"
							/>
						</div>

						<div className="col-md-3">
							<label className="form-label">Maximum Comp</label>
							<input
								className="form-control"
								value={form.maxPay}
								onChange={(e) => handleChange('maxPay', e.target.value)}
								placeholder="e.g. 300"
							/>
						</div>

						<div className="col-md-4">
							<label className="form-label">Status</label>
							<select
								className="form-select"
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

						<div className="col-md-4">
							<label className="form-label">Posting Link</label>
							<input
								className="form-control"
								type="url"
								value={form.postingLink}
								onChange={(e) => handleChange('postingLink', e.target.value)}
							/>
						</div>

						<div className="col-md-4">
							<label className="form-label">Login Link</label>
							<input
								className="form-control"
								type="url"
								value={form.loginLink}
								onChange={(e) => handleChange('loginLink', e.target.value)}
							/>
						</div>

						<div className="col-md-6">
							<label className="form-label">Resume</label>
							<input
								className="form-control"
								key={resumeInputKey}
								type="file"
								accept="application/pdf,.pdf"
								onChange={(e) => setResumeFile(e.target.files?.[0] ?? null)}
							/>
						</div>

						<div className="col-md-6">
							<label className="form-label">Note</label>
							<textarea
								className="form-control"
								rows={3}
								type="text"
								value={form.note?.noteText?? ''}
								onChange={(e) => handleNoteChange(e.target.value)}
							/>
						</div>

						<div className="col-12 mt-4">
							<div className="mb-3">
								{success ? (
									<div className="alert alert-success">Entry saved.</div>
								) : error ? (
									<div className="alert alert-danger">{error}</div>
								) : null}
							</div>
							<div className="d-grid gap-2 d-sm-flex justify-content-sm-end">
								<button type="button" className="btn btn-secondary me-2" onClick={() => window.history.back()}>
									Cancel
								</button>
								<button type="submit" className="btn btn-primary" disabled={submitting}>
									{submitting ? 'Saving...' : 'Save Entry'}
								</button>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>
	);
}

export default AddNewApplication;
