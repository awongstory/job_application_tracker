import { useState } from 'react';
import { dadJokes, type DadJoke } from '../types/DadJokes';

function getRandomJoke(): DadJoke {
	const index = Math.floor(Math.random() * dadJokes.length);
	return dadJokes[index];
}

export default function Home() {
	const [dadJoke, setDadJokes] = useState<DadJoke>(() => getRandomJoke());

	return (
		<div className="container mt-5">
			<div className="p-5 mb-4 bg-light rounded-3 border shadow-sm">
				<div className="container-fluid py-5">
					<h1 className="display-5 fw-bold mb-4 text-primary">Job Application Tracker</h1>
					<p className="lead mb-4 text-muted">Manage your job search efficiently. Track applications, deadlines, and statuses in one place.</p>
					<hr className="my-4" />
					<div className="card bg-white shadow-sm mb-4">
						<div className="card-body">
							<h5 className="card-title text-secondary">Daily Motivation</h5>
							<p className="card-text fs-4 italic">"{dadJoke.text}"</p>
						</div>
					</div>
					<div className="d-grid gap-2 d-sm-flex justify-content-sm-center mt-5">
						<button className="btn btn-primary btn-lg px-4 gap-3" onClick={() => window.location.href='/dashboard'}>
							Go to Dashboard
						</button>
						<button className="btn btn-outline-primary btn-lg px-4 gap-3" onClick={() => window.location.href='/add-entry'}>
							Add New Application
						</button>
					</div>
				</div>
			</div>
		</div>
	);
}
