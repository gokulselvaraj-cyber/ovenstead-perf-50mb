export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Counterparty {
  id: string;
  channel: string;
  status: string;
  accountId?: string;
  note: string;
  productCode: string;
  expiryDate?: string;
  ratePercent: number;
  active: boolean;
  score?: number;
  region: string;
  limitAmount: number;
  priority?: number;
  approvedBy: string;
  createdAt: string;
  amount?: number;
  riskBand: string;
  customerId: string;
  dueDate?: string;
  updatedAt: string;
  externalId: string;
  attempts?: number;
  effectiveDate: string;
  reasonCode: string;
  term?: number;
  currency: string;
  branchCode: string;
  feeAmount?: number;
  reference: string;
}
