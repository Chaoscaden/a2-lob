package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public abstract class TradingAgent implements INewsObserver {
	protected Trader t;
	protected StockExchange exc;
	protected NewsBoard news;
	private ITradingStrategy strategy;

	public TradingAgent(Trader t, StockExchange e, NewsBoard n) {
		this.t = t;
		this.exc = e;
		this.news = n;
		this.news.registerObserver(this);
	}

	public void setStrategy(ITradingStrategy strategy) {
		this.strategy = strategy;
	}

	@Override
	public void update(Event e) {
		examineEvent(e);
	}

	public void timeAdvancedTo(long time) {
		pollForEvents(time);
	}

	private void examineEvent(Event e) {
		int positionInSecurity = exc.getAccounts().getTraderAccount(t).getPosition(e.getSecrity().getTicker());
		if (positionInSecurity > 0) {
			actOnEvent(e, positionInSecurity, exc.getPrice(e.getSecrity().getTicker()));
		}
	}

	private void pollForEvents(long time) {
		Event e = news.getEventAt(time);
		if (e != null) {
			examineEvent(e);
		}
	}

	protected void actOnEvent(Event e, int pos, int price) {
		strategy.actOnEvent(e, pos, price);
	}
}