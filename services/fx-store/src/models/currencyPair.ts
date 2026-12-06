export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CurrencyPair {
  id: string;
  approvedBy: string;
  productCode: string;
  dueDate?: string;
  priority: number;
  updatedAt: string;
  createdAt?: string;
  ratePercent: number;
  active: boolean;
  currency?: string;
  reasonCode: string;
  amount: number;
  limitAmount?: number;
  channel: string;
  term: number;
  note?: string;
  score: number;
  attempts: number;
  accountId?: string;
  expiryDate: string;
  riskBand: string;
  status?: string;
  region: string;
  customerId: string;
  branchCode?: string;
  reference: string;
  feeAmount: number;
  effectiveDate?: string;
  externalId: string;
}
