export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Counterparty {
  id: string;
  region: string;
  customerId: string;
  dueDate?: string;
  externalId: string;
  currency: string;
  note?: string;
  attempts: number;
  amount: number;
  approvedBy?: string;
  reasonCode: string;
  term: number;
  reference?: string;
  effectiveDate: string;
  accountId: string;
  priority?: number;
  active: boolean;
  productCode: string;
  status?: string;
  expiryDate: string;
  ratePercent: number;
  riskBand?: string;
  updatedAt: string;
  branchCode: string;
  feeAmount?: number;
  score: number;
  channel: string;
  limitAmount?: number;
  createdAt: string;
}
