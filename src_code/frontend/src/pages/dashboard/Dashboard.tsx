export default function DashboardPage() {
  const previewBackground =
    "linear-gradient(100deg, rgba(18, 13, 6, 0.75), rgba(18, 13, 6, 0.08)), url('https://images.unsplash.com/photo-1559028006-448665bd7c7f?auto=format&fit=crop&w=1400&q=80')";

  return (
    <main>
      <section className="container mt-12 grid grid-cols-1 items-end gap-5 border-b border-border pb-8 md:mt-[86px] md:grid-cols-[1.2fr_1fr] md:gap-14">
        <div>
          <p className="mb-2 text-[13px] font-bold uppercase tracking-[0.12em] text-muted">
            Design Track
          </p>
          <h1 className="m-0 text-4xl leading-[1.05] tracking-[-0.02em] md:text-[3.7rem]">
            UI/UX Design Course
          </h1>
        </div>
        <p className="m-0 text-base leading-[1.7] text-muted md:text-[1.14rem]">
          Welcome to our UI/UX Design course. This program helps you build
          practical skills in user research, interaction design, wireframing,
          prototyping, and usability testing through modern, project-based
          lessons.
        </p>
      </section>

      <section
        className="container mt-10 grid min-h-[260px] place-items-center overflow-hidden rounded-2xl bg-cover bg-center shadow-[0_22px_48px_rgba(21,18,9,0.16)] md:mt-[68px] md:min-h-[460px]"
        style={{ backgroundImage: previewBackground }}
        aria-label="Course preview"
      >
        <button
          type="button"
          className="h-[82px] w-[82px] rounded-full border border-white/70 bg-white/20 text-base font-bold tracking-[0.02em] text-white backdrop-blur-sm transition hover:scale-105 hover:bg-white/30"
          aria-label="Play course preview"
        >
          Play
        </button>
      </section>

      <section
        className="container mb-[84px] mt-11 grid grid-cols-1 gap-[18px] md:grid-cols-3"
        aria-label="Highlights"
      >
        <article className="rounded-xl border border-slate-200 bg-white p-[22px]">
          <h2 className="mb-[10px] mt-0 text-[1.08rem] font-semibold">
            Learn From Industry Mentors
          </h2>
          <p className="m-0 text-muted">
            Structured lessons, practical assignments, and direct feedback from
            mentors who build real products.
          </p>
        </article>
        <article className="rounded-xl border border-slate-200 bg-white p-[22px]">
          <h2 className="mb-[10px] mt-0 text-[1.08rem] font-semibold">
            Portfolio-Ready Projects
          </h2>
          <p className="m-0 text-muted">
            Complete end-to-end projects with case studies you can present in
            interviews and freelance proposals.
          </p>
        </article>
        <article className="rounded-xl border border-slate-200 bg-white p-[22px]">
          <h2 className="mb-[10px] mt-0 text-[1.08rem] font-semibold">
            Flexible Schedule
          </h2>
          <p className="m-0 text-muted">
            Learn at your own pace with weekly checkpoints and focused resources
            for every module.
          </p>
        </article>
      </section>
    </main>
  );
}
